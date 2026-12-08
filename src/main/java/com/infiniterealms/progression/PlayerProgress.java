package com.infiniterealms.progression;

import com.infiniterealms.InfiniteRealms;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Guarda o PlayerData dentro do NBT persistente do jogador (getPersistentData), sob a chave "infiniterealms".
 * Sobrevive a morte (copia no Clone), a relogar e a reiniciar o servidor. Nao depende de capability para o dado nao se perder
 * se o mod for removido e recolocado.
 */
@Mod.EventBusSubscriber(modid = InfiniteRealms.MODID)
public final class PlayerProgress {
    public static final String KEY = "infiniterealms";

    private PlayerProgress() {}

    public static PlayerData get(Player p) {
        CompoundTag root = p.getPersistentData();
        return PlayerDataNbt.read(root.getCompound(KEY));
    }

    public static void save(Player p, PlayerData d) {
        p.getPersistentData().put(KEY, PlayerDataNbt.write(d));
    }

    /** Le, aplica uma mudanca e grava de volta. Retorna o estado final. */
    public static PlayerData edit(Player p, java.util.function.Consumer<PlayerData> change) {
        PlayerData d = get(p);
        change.accept(d);
        save(p, d);
        return d;
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone e) {
        // na morte o jogador novo nao herda o NBT persistente sozinho: copia a progressao
        CompoundTag old = e.getOriginal().getPersistentData();
        if (old.contains(KEY)) e.getEntity().getPersistentData().put(KEY, old.getCompound(KEY).copy());
    }

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent e) {
        if (e.getEntity() instanceof ServerPlayer sp && !sp.getPersistentData().contains(KEY)) save(sp, new PlayerData());
    }
}
