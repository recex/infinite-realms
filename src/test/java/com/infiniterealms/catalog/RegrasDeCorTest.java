package com.infiniterealms.catalog;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Regras 4 e 5 do documento: nao substituir as cores definidas; nao misturar o verde do Tempo com o amarelo do Nuclear.
 * Medidas por MATIZ (HSV), nao por impressao: o verde tem matiz em 80..170 graus e o amarelo/dourado em 38..65 graus.
 */
class RegrasDeCorTest {

    private static String hex(int c) { return String.format("#%06X (matiz %.0f, sat %.2f)", c, Palette.hue(c), Palette.saturation(c)); }

    @Test
    void tempoUsaSoVerde() {
        Palette p = Spells.byId("time").palette();
        for (int c : p.all()) assertTrue(Palette.isGreenish(c), "Tempo com cor nao-verde: " + hex(c));
        // as duas cores principais sao verde-esmeralda e verde-neon, com saturacao de verdade (nao cinza)
        assertTrue(Palette.saturation(p.primary()) > 0.6f, "primaria do Tempo nao e um verde saturado");
        assertTrue(Palette.saturation(p.secondary()) > 0.6f, "secundaria do Tempo nao e um verde saturado");
        assertTrue(Palette.value(p.secondary()) > 0.95f, "o verde-neon precisa ser bem brilhante");
    }

    @Test
    void nuclearUsaSoAmareloDouradoEBranco() {
        Palette p = Spells.byId("nuclear").palette();
        for (int c : p.all()) assertTrue(Palette.isYellowish(c), "Nuclear com cor fora do amarelo: " + hex(c));
        assertFalse(Palette.isGreenish(p.primary()) && !Palette.isNeutral(p.primary()), "Nuclear nao pode ter verde como cor principal");
        assertTrue(Palette.saturation(p.primary()) > 0.8f, "amarelo-neon precisa ser saturado");
        assertTrue(Palette.isNeutral(p.glow()), "o nucleo luminoso do Nuclear e branco");
    }

    @Test
    void tempoENuclearNaoSeMisturam() {
        Palette t = Spells.byId("time").palette(), n = Spells.byId("nuclear").palette();
        for (int c : t.all()) assertFalse(!Palette.isNeutral(c) && Palette.isYellowish(c), "Tempo tem amarelo: " + hex(c));
        for (int c : n.all()) assertFalse(!Palette.isNeutral(c) && Palette.isGreenish(c), "Nuclear tem verde: " + hex(c));
        assertNotEquals(t.primary(), n.primary());
    }

    @Test
    void auraOmnipotenteVerdeEAuraNuclearAmarela() {
        for (AuraDef a : Auras.all()) {
            if (a.id().equals("omnipotent")) for (int c : a.palette().all()) assertTrue(Palette.isGreenish(c), "Aura Omnipotente nao-verde: " + hex(c));
            if (a.id().equals("nuclear")) for (int c : a.palette().all()) assertTrue(Palette.isYellowish(c), "Aura Nuclear nao-amarela: " + hex(c));
        }
    }

    @Test
    void armadurasOmnipotenteENuclearSeguemAsCores() {
        for (var s : ArmorSets.all()) {
            if (s.id().equals("omnipotent")) for (int c : s.palette().all()) assertTrue(Palette.isGreenish(c), "Armadura Omnipotente nao-verde: " + hex(c));
            if (s.id().equals("nuclear")) for (int c : s.palette().all()) assertTrue(Palette.isYellowish(c), "Armadura Nuclear nao-amarela: " + hex(c));
        }
    }

    @Test
    void dimensaoDoTempoVerdeEDouradaENuclearAmarelaDouradaEBranca() {
        DimensionDef t = Dimensions.all().stream().filter(d -> d.id().equals("time")).findFirst().orElseThrow();
        DimensionDef n = Dimensions.all().stream().filter(d -> d.id().equals("nuclear")).findFirst().orElseThrow();
        assertTrue(Palette.isGreenish(t.palette().primary()), "Dimensao do Tempo: primaria deve ser verde");
        assertTrue(Palette.isYellowish(t.palette().secondary()) && !Palette.isNeutral(t.palette().secondary()), "Dimensao do Tempo: secundaria deve ser dourada");
        assertTrue(Palette.isYellowish(n.palette().primary()), "Dimensao Nuclear: primaria deve ser amarela");
        assertTrue(Palette.isYellowish(n.palette().secondary()), "Dimensao Nuclear: secundaria deve ser dourada");
        assertTrue(Palette.isNeutral(n.palette().glow()), "Dimensao Nuclear: brilho deve ser branco");
        for (int c : n.palette().all()) assertFalse(!Palette.isNeutral(c) && Palette.isGreenish(c), "Dimensao Nuclear com verde: " + hex(c));
    }

    @Test
    void espadasOmnipotenteENuclearUsamAMagiaDeCorCerta() {
        assertEquals("time", Swords.all().stream().filter(s -> s.id().equals("omnipotent")).findFirst().orElseThrow().spellId());
        assertEquals("nuclear", Swords.all().stream().filter(s -> s.id().equals("nuclear")).findFirst().orElseThrow().spellId());
    }

    @Test
    void chefesDeTempoENuclearSaoSupremoDivino() {
        assertTrue(Bosses.all().stream().filter(b -> b.id().equals("time_god") || b.id().equals("nuclear_god")).allMatch(BossDef::supremeDivine));
    }

    @Test
    void medidorDeMatizFunciona() {
        // sanidade do proprio medidor: se ele estiver errado, os testes de cor nao provam nada
        assertTrue(Palette.isGreenish(0x00FF00));
        assertFalse(Palette.isGreenish(0xFFFF00), "amarelo puro nao e verde");
        assertFalse(Palette.isGreenish(0xFF0000));
        assertFalse(Palette.isGreenish(0x0000FF));
        assertTrue(Palette.isYellowish(0xFFFF00));
        assertTrue(Palette.isYellowish(0xFFD700), "dourado e amarelo");
        assertFalse(Palette.isYellowish(0x00FF00), "verde puro nao e amarelo");
        assertFalse(Palette.isYellowish(0xFF0000));
        assertTrue(Palette.isNeutral(0xFFFFFF));
        assertFalse(Palette.isNeutral(0x39FF88));
    }
}
