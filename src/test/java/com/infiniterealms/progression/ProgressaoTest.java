package com.infiniterealms.progression;

import com.infiniterealms.catalog.SpellDef;
import com.infiniterealms.catalog.Spells;
import com.infiniterealms.rarity.Rarity;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ProgressaoTest {

    // ------------------------------------------------------------------ curva
    @Test
    void curvaDeXpCrescenteESemSaltosAbsurdos() {
        long ant = 0;
        for (int l = 1; l < XpCurve.MAX_LEVEL; l++) {
            long x = XpCurve.xpToNext(l);
            assertTrue(x > ant, "curva nao cresce no nivel " + l);
            assertTrue(x < ant * 1.5 + 100, "salto grande demais no nivel " + l + ": " + ant + " -> " + x);
            ant = x;
        }
    }

    @Test
    void jogadorComecaFracoEEvoluiGradualmente() {
        assertTrue(XpCurve.xpToNext(1) <= 100, "primeiro nivel deve ser rapido");
        assertTrue(XpCurve.totalXpForLevel(10) < XpCurve.totalXpForLevel(50) / 8, "o fim deve exigir muito mais que o comeco");
        assertTrue(XpCurve.totalXpForLevel(XpCurve.MAX_LEVEL) < 2_000_000, "nivel maximo nao pode exigir um numero inalcancavel");
    }

    @Test
    void totalXpELevelForTotalXpSaoInversos() {
        for (int l = 1; l <= XpCurve.MAX_LEVEL; l++) {
            long t = XpCurve.totalXpForLevel(l);
            assertEquals(l, XpCurve.levelForTotalXp(t), "inverso falha no nivel " + l);
            if (l > 1) assertEquals(l - 1, XpCurve.levelForTotalXp(t - 1), "um XP antes ainda e o nivel anterior (" + l + ")");
        }
    }

    @Test
    void naoPassaDoNivelMaximoNemTravaComXpGigante() {
        PlayerData d = new PlayerData();
        d.addXp(Long.MAX_VALUE / 4);
        assertEquals(XpCurve.MAX_LEVEL, d.level());
        assertEquals(0, d.xpIntoLevel());
        assertEquals(0, d.addXp(1000), "no nivel maximo nao sobe mais");
    }

    @Test
    void subirVariosNiveisDeUmaVezConcedeSpinsParaCadaUm() {
        PlayerData d = new PlayerData();
        int spins0 = d.spins();
        int subiu = d.addXp(XpCurve.totalXpForLevel(10));
        assertEquals(9, subiu);
        assertEquals(10, d.level());
        // 9 niveis x 1 spin + bonus de +2 ao alcancar o nivel 10
        assertEquals(spins0 + 9 + 2, d.spins());
    }

    @Test
    void xpNegativoOuZeroNaoFazNada() {
        PlayerData d = new PlayerData();
        assertEquals(0, d.addXp(0)); assertEquals(0, d.addXp(-50));
        assertEquals(1, d.level()); assertEquals(0, d.xpIntoLevel());
    }

    // ------------------------------------------------------------------ sorteio
    @Test
    void probabilidadesSomamUm() {
        double s = 0;
        for (SpellDef d : Spells.all()) s += SpinTable.probability(d);
        assertEquals(1.0, s, 1e-9);
    }

    @Test
    void quantoMaisRaraMenorAChanceDeCadaMagia() {
        double ant = Double.MAX_VALUE;
        for (Rarity r : Rarity.values()) {
            for (SpellDef d : Spells.ofRarity(r)) {
                double p = SpinTable.probability(d);
                assertTrue(p < ant, "magia " + d.name() + " (" + r + ") nao e mais rara que a anterior");
            }
            ant = SpinTable.probability(Spells.ofRarity(r).get(0));
        }
        SpellDef nuclear = Spells.byId("nuclear");
        assertTrue(SpinTable.probability(nuclear) < 0.002, "Supremo Divino precisa ser raro de verdade");
    }

    @Test
    void sorteioSimuladoRespeitaAsProbabilidades() {
        Random rng = new Random(12345);
        int n = 200_000; Map<Rarity, Integer> cont = new EnumMap<>(Rarity.class);
        for (int i = 0; i < n; i++) cont.merge(SpinTable.roll(rng).rarity(), 1, Integer::sum);
        double total = SpinTable.totalWeight();
        for (Rarity r : Rarity.values()) {
            double esperado = r.spinWeight() * Spells.ofRarity(r).size() / total, obtido = cont.getOrDefault(r, 0) / (double) n;
            assertEquals(esperado, obtido, Math.max(0.004, esperado * 0.25), "frequencia de " + r);
        }
    }

    @Test
    void spinGastaUmEDesbloqueiaEEquipaAPrimeira() {
        PlayerData d = new PlayerData();
        int antes = d.spins();
        var r = d.spin(new Random(1));
        assertNotNull(r);
        assertEquals(antes - 1, d.spins());
        assertTrue(d.has(r.spell().id()));
        assertEquals(r.spell().id(), d.equipped());
        assertTrue(r.isNew());
    }

    @Test
    void semSpinsNaoGira() {
        PlayerData d = new PlayerData();
        while (d.spins() > 0) d.spin(new Random(2));
        assertNull(d.spin(new Random(3)));
    }

    @Test
    void magiaRepetidaNaoDuplicaEViraXp() {
        PlayerData d = new PlayerData();
        d.addSpins(500);
        Random rng = new Random(7);
        long xpAntes = d.totalXp();
        boolean achouRepetida = false;
        for (int i = 0; i < 400 && d.spins() > 0; i++) {
            var r = d.spin(rng);
            if (!r.isNew()) { achouRepetida = true; assertTrue(r.xpRefund() > 0, "repetida precisa devolver XP"); }
        }
        assertTrue(achouRepetida, "com 400 spins tem que repetir");
        assertEquals(d.unlocked().size(), new HashSet<>(d.unlocked()).size());
        assertTrue(d.totalXp() > xpAntes);
    }

    // ------------------------------------------------------------------ equipar e requisitos
    @Test
    void naoEquipaMagiaQueNaoTemNemSemNivelSuficiente() {
        PlayerData d = new PlayerData();
        assertFalse(d.equip("nuclear"), "nao tem a magia");
        d.unlock("nuclear");
        assertFalse(d.equip("nuclear"), "nivel 1 nao alcanca Supremo Divino");
        d.addXp(XpCurve.totalXpForLevel(Rarity.SUPREMO_DIVINO.requiredLevel));
        assertTrue(d.equip("nuclear"));
        assertEquals("nuclear", d.equipped());
        assertFalse(d.equip("magia_que_nao_existe"));
    }

    @Test
    void unlockDeIdInexistenteEIgnorado() {
        PlayerData d = new PlayerData();
        assertFalse(d.unlock("xyz"));
        assertTrue(d.unlocked().isEmpty());
    }

    // ------------------------------------------------------------------ serializacao
    @Test
    void ciclaSerializacaoSemPerderNada() {
        PlayerData d = new PlayerData();
        d.addXp(XpCurve.totalXpForLevel(23) + 17);
        d.unlock("fire"); d.unlock("time"); d.unlock("ice");
        d.equip("fire");
        d.spin(new Random(9));
        PlayerData e = PlayerData.fromMap(d.toMap());
        assertEquals(d.level(), e.level());
        assertEquals(d.xpIntoLevel(), e.xpIntoLevel());
        assertEquals(d.spins(), e.spins());
        assertEquals(d.unlocked(), e.unlocked());
        assertEquals(d.equipped(), e.equipped());
        assertEquals(d.toMap(), e.toMap());
    }

    @Test
    void dadoCorrompidoOuAntigoNaoQuebra() {
        assertDoesNotThrow(() -> PlayerData.fromMap(null));
        assertDoesNotThrow(() -> PlayerData.fromMap(new HashMap<>()));
        Map<String, Object> lixo = new HashMap<>();
        lixo.put("level", 99999); lixo.put("xp", -5); lixo.put("spins", -10);
        lixo.put("unlocked", List.of("fire", "magia_removida", "time"));
        lixo.put("equipped", "magia_removida");
        PlayerData d = PlayerData.fromMap(lixo);
        assertEquals(XpCurve.MAX_LEVEL, d.level(), "nivel absurdo e limitado");
        assertEquals(0, d.xpIntoLevel()); assertEquals(0, d.spins());
        assertEquals(Set.of("fire", "time"), d.unlocked(), "ids que nao existem mais sao descartados");
        assertTrue(d.unlocked().contains(d.equipped()), "equipada invalida cai para uma magia que o jogador tem");
    }

    @Test
    void xpAcimaDoTetoDoNivelEhCorrigidoAoCarregar() {
        Map<String, Object> m = new HashMap<>();
        m.put("level", 5); m.put("xp", 10_000_000L);
        PlayerData d = PlayerData.fromMap(m);
        assertTrue(d.xpIntoLevel() < d.xpToNext());
    }
}
