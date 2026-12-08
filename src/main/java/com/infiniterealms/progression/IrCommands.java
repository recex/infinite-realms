package com.infiniterealms.progression;

import com.infiniterealms.InfiniteRealms;
import com.infiniterealms.catalog.SpellDef;
import com.infiniterealms.catalog.Spells;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Random;

/**
 * Comandos /ir para testar a progressao em jogo. Jogador comum: info, spin, equip. Operador (nivel 2): xp, spins, unlock, reset.
 */
@Mod.EventBusSubscriber(modid = InfiniteRealms.MODID)
public final class IrCommands {
    private static final Random RNG = new Random();

    private IrCommands() {}

    @SubscribeEvent
    public static void register(RegisterCommandsEvent e) { register(e.getDispatcher()); }

    static void register(CommandDispatcher<CommandSourceStack> d) {
        d.register(Commands.literal("ir")
                .then(Commands.literal("info").executes(c -> info(c.getSource().getPlayerOrException())))
                .then(Commands.literal("spin").executes(c -> spin(c.getSource().getPlayerOrException())))
                .then(Commands.literal("equip")
                        .then(Commands.argument("magia", StringArgumentType.word())
                                .suggests((c, b) -> net.minecraft.commands.SharedSuggestionProvider.suggest(Spells.all().stream().map(SpellDef::id), b))
                                .executes(c -> equip(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "magia")))))
                .then(Commands.literal("xp").requires(s -> s.hasPermission(2))
                        .then(Commands.argument("quantidade", IntegerArgumentType.integer(1))
                                .executes(c -> xp(c.getSource().getPlayerOrException(), IntegerArgumentType.getInteger(c, "quantidade")))))
                .then(Commands.literal("spins").requires(s -> s.hasPermission(2))
                        .then(Commands.argument("quantidade", IntegerArgumentType.integer(1, 1000))
                                .executes(c -> spins(c.getSource().getPlayerOrException(), IntegerArgumentType.getInteger(c, "quantidade")))))
                .then(Commands.literal("unlock").requires(s -> s.hasPermission(2))
                        .then(Commands.argument("magia", StringArgumentType.word())
                                .suggests((c, b) -> net.minecraft.commands.SharedSuggestionProvider.suggest(Spells.all().stream().map(SpellDef::id), b))
                                .executes(c -> unlock(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "magia")))))
                .then(Commands.literal("reset").requires(s -> s.hasPermission(2))
                        .executes(c -> reset(c.getSource().getPlayerOrException()))));
    }

    private static void say(ServerPlayer p, String s) { p.sendSystemMessage(Component.literal(s)); }

    static int info(ServerPlayer p) {
        PlayerData d = PlayerProgress.get(p);
        say(p, "§6[Infinite Realms] §fNivel §e" + d.level() + " §7(" + d.xpIntoLevel() + "/" + d.xpToNext() + " XP) §fSpins: §b" + d.spins());
        String eq = d.equipped();
        SpellDef s = eq == null ? null : Spells.byId(eq);
        say(p, "§fEquipada: " + (s == null ? "§7nenhuma" : colored(s) + s.name()) + " §7| magias: §f" + d.unlocked().size() + "/" + Spells.all().size());
        return 1;
    }

    private static String colored(SpellDef s) { return String.format("§x§%1$s§%2$s§%3$s§%4$s§%5$s§%6$s", hex(s.rarity().color)); }
    private static Object[] hex(int c) { String h = String.format("%06X", c); Object[] o = new Object[6]; for (int i = 0; i < 6; i++) o[i] = h.charAt(i); return o; }

    static int spin(ServerPlayer p) {
        PlayerData[] box = new PlayerData[1];
        PlayerData.SpinResult[] res = new PlayerData.SpinResult[1];
        PlayerProgress.edit(p, d -> { res[0] = d.spin(RNG); box[0] = d; });
        if (res[0] == null) { say(p, "§cSem spins. Suba de nivel para ganhar mais."); return 0; }
        SpellDef s = res[0].spell();
        say(p, "§6[Spin] §fSaiu: " + colored(s) + s.name() + " §7(" + s.rarity().displayName + ")"
                + (res[0].isNew() ? " §a§lNOVA!" : " §7(repetida: +" + res[0].xpRefund() + " XP)"));
        return 1;
    }

    static int equip(ServerPlayer p, String id) {
        boolean[] ok = new boolean[1];
        PlayerProgress.edit(p, d -> ok[0] = d.equip(id));
        say(p, ok[0] ? "§aEquipada: " + id : "§cNao deu: voce nao tem essa magia, o id nao existe ou seu nivel e baixo para a raridade dela.");
        return ok[0] ? 1 : 0;
    }

    static int xp(ServerPlayer p, int n) {
        int[] up = new int[1];
        PlayerProgress.edit(p, d -> up[0] = d.addXp(n));
        say(p, "§a+" + n + " XP" + (up[0] > 0 ? " §e(subiu " + up[0] + " nivel(is)!)" : ""));
        return 1;
    }

    static int spins(ServerPlayer p, int n) { PlayerProgress.edit(p, d -> d.addSpins(n)); say(p, "§a+" + n + " spins"); return 1; }

    static int unlock(ServerPlayer p, String id) {
        boolean[] ok = new boolean[1];
        PlayerProgress.edit(p, d -> ok[0] = d.unlock(id));
        say(p, ok[0] ? "§aDesbloqueada: " + id : "§cId inexistente ou ja desbloqueada.");
        return ok[0] ? 1 : 0;
    }

    static int reset(ServerPlayer p) { PlayerProgress.save(p, new PlayerData()); say(p, "§cProgressao zerada."); return 1; }
}
