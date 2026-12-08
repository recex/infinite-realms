package com.infiniterealms.progression;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtIo;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/** Ponte NBT: o dado do jogador precisa sobreviver a gravar em bytes (como o save do mundo) e ler de volta. */
class NbtRoundTripTest {

    private static CompoundTag viaDisco(CompoundTag t) throws Exception {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        NbtIo.write(t, new DataOutputStream(bos));
        return NbtIo.read(new DataInputStream(new ByteArrayInputStream(bos.toByteArray())));
    }

    @Test
    void idaEVoltaPeloNbtMantemTudo() throws Exception {
        PlayerData d = new PlayerData();
        d.addXp(XpCurve.totalXpForLevel(37) + 123);
        d.unlock("fire"); d.unlock("nuclear"); d.unlock("time"); d.unlock("creation");
        d.equip("fire");
        d.addSpins(40);
        Random rng = new Random(5);
        for (int i = 0; i < 20; i++) d.spin(rng);
        PlayerData lido = PlayerDataNbt.read(viaDisco(PlayerDataNbt.write(d)));
        assertEquals(d.toMap(), lido.toMap(), "o save no disco perdeu ou alterou algo");
    }

    @Test
    void nbtVazioOuAusenteViraJogadorNovo() {
        PlayerData novo = PlayerDataNbt.read(new CompoundTag());
        assertEquals(1, novo.level());
        assertEquals(PlayerData.STARTING_SPINS, novo.spins());
        assertTrue(novo.unlocked().isEmpty());
        assertEquals(1, PlayerDataNbt.read(null).level());
    }

    @Test
    void nbtComIdDeMagiaRemovidaNaoQuebra() throws Exception {
        PlayerData d = new PlayerData(); d.unlock("fire");
        CompoundTag t = PlayerDataNbt.write(d);
        t.getList("unlocked", 8).add(net.minecraft.nbt.StringTag.valueOf("magia_que_foi_removida_numa_atualizacao"));
        PlayerData lido = PlayerDataNbt.read(viaDisco(t));
        assertEquals(java.util.Set.of("fire"), lido.unlocked());
    }

    @Test
    void estadoDeJogadorAntigoSemCamposNovosAindaCarrega() {
        CompoundTag antigo = new CompoundTag();
        antigo.putInt("level", 12);   // sem xp, spins, equipped, unlocked, history
        PlayerData d = PlayerDataNbt.read(antigo);
        assertEquals(12, d.level());
        assertEquals(PlayerData.STARTING_SPINS, d.spins());
    }
}
