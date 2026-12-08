package com.infiniterealms.catalog;

import com.infiniterealms.rarity.Rarity;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Garante que NADA do documento foi omitido, renomeado ou reordenado (regras 6 e "Nao remova, substitua ou renomeie").
 * As listas abaixo sao copias INDEPENDENTES do texto do documento, escritas a mao: se o codigo divergir, o teste falha.
 */
class CatalogoDoDocumentoTest {

    private static List<String> nomes(List<? extends Record> l, String componente) throws Exception {
        List<String> out = new ArrayList<>();
        for (Record r : l) out.add((String) r.getClass().getMethod(componente).invoke(r));
        return out;
    }

    // ------------------------------------------------------------------ raridades
    @Test
    void oitoRaridadesNaOrdemExata() {
        assertEquals(List.of("Comum", "Incomum", "Rara", "Épica", "Lendária", "Mítica", "Celestial", "Supremo Divino"),
                Arrays.stream(Rarity.values()).map(r -> r.displayName).collect(Collectors.toList()));
    }

    @Test
    void cadaRaridadeTemCorPoderRequisitoEParticulasProprias() {
        Set<Integer> cores = new HashSet<>();
        double anteriorDano = 0; int anteriorTier = 0, anteriorNivel = -1, anteriorPart = 0;
        for (Rarity r : Rarity.values()) {
            assertTrue(cores.add(r.color), "cor repetida em " + r);
            assertTrue(r.tier > anteriorTier, "tier nao cresce em " + r);
            assertTrue(r.damageMultiplier > anteriorDano, "poder nao cresce em " + r);
            assertTrue(r.requiredLevel > anteriorNivel, "nivel exigido nao cresce em " + r);
            assertTrue(r.particleDensity() > anteriorPart, "particulas nao diferem em " + r);
            assertFalse(r.requirement.isBlank(), "sem requisito de obtencao em " + r);
            anteriorTier = r.tier; anteriorDano = r.damageMultiplier; anteriorNivel = r.requiredLevel; anteriorPart = r.particleDensity();
        }
        assertEquals(1, Rarity.COMUM.tier);
        assertEquals(8, Rarity.SUPREMO_DIVINO.tier);
    }

    @Test
    void pesoDeSpinDiminuiComARaridade() {
        double ant = Double.MAX_VALUE;
        for (Rarity r : Rarity.values()) { assertTrue(r.spinWeight() < ant, "peso nao diminui em " + r); ant = r.spinWeight(); }
    }

    // ------------------------------------------------------------------ magias
    private static final List<String> MAGIAS = List.of(
            "Fogo", "Água", "Raio", "Vento", "Terra", "Gelo", "Natureza", "Veneno", "Sombras", "Magnetismo", "Sangue",
            "Solar", "Lunar", "Espacial", "Dracônica", "Gravitacional", "Cristalina", "Caótica", "Vazio", "Cósmica",
            "Espiritual", "Divina", "Dracônica Ancestral", "Destino", "Creation — Criação", "Destruction — Destruição",
            "Omnipotente — Tempo", "Nuclear");

    @Test
    void vinteEOitoMagiasComNomesEOrdemExatos() throws Exception {
        assertEquals(28, Spells.all().size());
        assertEquals(MAGIAS, nomes(Spells.all(), "name"));
    }

    @Test
    void raridadeDeCadaMagiaConformeODocumento() {
        Map<Rarity, List<String>> esperado = new LinkedHashMap<>();
        esperado.put(Rarity.COMUM, List.of("Fogo", "Água", "Raio", "Vento", "Terra"));
        esperado.put(Rarity.INCOMUM, List.of("Gelo", "Natureza", "Veneno"));
        esperado.put(Rarity.RARA, List.of("Sombras", "Magnetismo", "Sangue"));
        esperado.put(Rarity.EPICA, List.of("Solar", "Lunar", "Espacial", "Dracônica"));
        esperado.put(Rarity.LENDARIA, List.of("Gravitacional", "Cristalina", "Caótica"));
        esperado.put(Rarity.MITICA, List.of("Vazio", "Cósmica", "Espiritual", "Divina", "Dracônica Ancestral", "Destino"));
        esperado.put(Rarity.CELESTIAL, List.of("Creation — Criação", "Destruction — Destruição"));
        esperado.put(Rarity.SUPREMO_DIVINO, List.of("Omnipotente — Tempo", "Nuclear"));
        for (var e : esperado.entrySet()) {
            assertEquals(e.getValue(), Spells.ofRarity(e.getKey()).stream().map(SpellDef::name).collect(Collectors.toList()),
                    "magias de raridade " + e.getKey());
        }
    }

    private static List<String> ataques(String id) { return Spells.byId(id).attacks(); }

    @Test
    void ataquesDeCadaMagiaExatosEmOrdem() {
        assertEquals(List.of("Fireball", "Flame Burst", "Fire Dash", "Flame Tornado", "Infernal Dragon"), ataques("fire"));
        assertEquals(List.of("Water Orb", "Water Slash", "Tidal Wave", "Aqua Prison", "Sea Dragon"), ataques("water"));
        assertEquals(List.of("Thunder Bolt", "Lightning Slash", "Thunder Dash", "Electric Storm", "Thunder Dragon"), ataques("lightning"));
        assertEquals(List.of("Wind Slash", "Wind Blade", "Wind Dash", "Tornado", "Wind Dragon"), ataques("wind"));
        assertEquals(List.of("Earth Smash", "Stone Spikes", "Rock Wall", "Earthquake", "Earth Golem"), ataques("earth"));
        assertEquals(List.of("Ice Shard", "Frost Slash", "Frozen Prison", "Blizzard", "Ice Dragon"), ataques("ice"));
        assertEquals(List.of("Nature Roots", "Thorn Shot", "Forest Prison", "Nature Storm", "Forest Guardian"), ataques("nature"));
        assertEquals(List.of("Poison Orb", "Toxic Explosion", "Venom Chains", "Poison Storm", "Venom Serpent"), ataques("poison"));
        assertEquals(List.of("Shadow Slash", "Dark Pierce", "Shadow Dash", "Dark Prison", "Shadow Dragon"), ataques("shadow"));
        assertEquals(List.of("Magnetic Slash", "Metal Rain", "Magnetic Prison", "Gravity Attraction", "Magnetic Cataclysm"), ataques("magnetism"));
        assertEquals(List.of("Crimson Slash", "Blood Spear", "Crimson Chains", "Blood Dragon", "Blood Moon"), ataques("blood"));
        assertEquals(List.of("Solar Slash", "Sun Beam", "Solar Wings", "Solar Phoenix", "Supernova"), ataques("solar"));
        assertEquals(List.of("Moon Slash", "Lunar Eclipse", "Moonlight Spears", "Moon Dragon", "Moonfall"), ataques("lunar"));
        assertEquals(List.of("Cosmic Slash", "Space Rift", "Starfall", "Dimension Dash", "Galaxy Dragon"), ataques("space"));
        assertEquals(List.of("Dragon Slash", "Dragon Claw", "Dragon Breath", "Dragon Wings", "Dragon Summon"), ataques("draconic"));
        assertEquals(List.of("Gravity Slash", "Singularity", "Meteor Collapse", "Gravity Prison", "Black Hole Dragon", "World Pressure"), ataques("gravity"));
        assertEquals(List.of("Crystal Slash", "Crystal Spikes", "Crystal Prison", "Crystal Rain", "Crystal Guardian"), ataques("crystal"));
        assertEquals(List.of("Chaos Slash", "Reality Break", "Chaos Chains", "Chaos Storm", "Chaos Dragon"), ataques("chaos"));
        assertEquals(List.of("Void Slash", "Void Portal", "Abyss Hands", "Void Chains", "Void Dragon", "Dimension Collapse", "Abyssal Explosion"), ataques("void"));
        assertEquals(List.of("Star Slash", "Galaxy Explosion", "Cosmic Spears", "Nebula Storm", "Star Dragon", "Supernova", "Cosmic Annihilation"), ataques("cosmic"));
        assertEquals(List.of("Spirit Slash", "Soul Chains", "Phantom Blade", "Spirit Wolves", "Guardian Spirit", "Soul Storm", "Spirit Cataclysm"), ataques("spirit"));
        assertEquals(List.of("Divine Slash", "Holy Judgment", "Heavenly Spears", "Angel Wings", "Divine Dragon", "Heaven's Wrath", "God's Destruction"), ataques("divine"));
        assertEquals(List.of("Dragon Soul", "Primordial Claw", "Dragon Breath", "Ancient Roar", "Dragon Army", "Worldbreaker Dragon", "Primordial Cataclysm"), ataques("ancient_dragon"));
        assertEquals(List.of("Fate Slash", "Destiny Mark", "Fate Chains", "Future Sight", "Final Judgment", "Destiny Storm", "Fate Collapse"), ataques("fate"));
        assertEquals(List.of("Creation Slash", "Genesis Spear", "World Builder", "Celestial Wings", "Star Genesis", "Divine Creation", "Genesis Collapse"), ataques("creation"));
        assertEquals(List.of("Annihilation Slash", "World Breaker", "Ruin Spears", "Dark Singularity", "Apocalypse Dragon", "Reality Rupture", "Absolute Destruction"), ataques("destruction"));
        assertEquals(List.of("Temporal Slash", "Time Stop", "Time Reversal", "Chrono Dash", "Time Dragon", "Timeline Break", "Eternal Prison", "Time Dominion"), ataques("time"));
        assertEquals(List.of("Nuclear Slash", "Nuclear Beam", "Radiation Field", "Nuclear Rain", "Nuclear Explosion", "Nuclear Dragon", "Core Meltdown", "World Detonation"), ataques("nuclear"));
    }

    @Test
    void supremasEPassivasNomeadasNoDocumento() {
        assertEquals("Creation God", Spells.byId("creation").supreme());
        assertEquals("Destruction God", Spells.byId("destruction").supreme());
        assertEquals("Omnipotent God", Spells.byId("time").supreme());
        assertEquals("Omnipotent Authority", Spells.byId("time").passive());
        assertEquals("Nuclear God", Spells.byId("nuclear").supreme());
        assertEquals("Nuclear Authority", Spells.byId("nuclear").passive());
    }

    @Test
    void totalDeAtaquesBate() {
        // contado a mao pelo documento: 17 magias de 5 ataques (85) + Gravitacional 6 + 8 magias de 7 (56) + Tempo e Nuclear de 8 (16)
        int total = Spells.all().stream().mapToInt(SpellDef::attackCount).sum();
        assertEquals(85 + 6 + 56 + 16, total);
        assertEquals(163, total);
        assertEquals(17, Spells.all().stream().filter(d -> d.attackCount() == 5).count());
        assertEquals(8, Spells.all().stream().filter(d -> d.attackCount() == 7).count());
        assertEquals(2, Spells.all().stream().filter(d -> d.attackCount() == 8).count());
    }

    // ------------------------------------------------------------------ espadas
    private static final List<String> ESPADAS = List.of(
            "Espada do Trovão", "Espada Infernal", "Espada Glacial", "Espada das Sombras", "Espada Celestial",
            "Espada Gravitacional", "Espada Dracônica", "Espada Espacial", "Espada do Caos", "Espada do Destino",
            "Espada do Oceano", "Espada Venenosa", "Espada da Natureza",
            "Espada Carmesim", "Espada Magnética", "Espada Cristalina",
            "Espada Solar", "Espada Lunar", "Espada Galáctica", "Espada Dracônica Ancestral",
            "Espada do Colapso Gravitacional", "Espada do Vazio", "Espada da Destruição",
            "Espada Cósmica", "Espada Divina", "Espada Espiritual", "Espada do Dragão Primordial", "Espada da Criação",
            "Espada da Aniquilação", "Espada da Eternidade",
            "Espada Nuclear", "Espada Omnipotente", "Espada do Infinito", "Espada da Realidade");

    @Test
    void trintaEQuatroEspadasComNomesEOrdemExatos() throws Exception {
        assertEquals(34, Swords.all().size());
        assertEquals(ESPADAS, nomes(Swords.all(), "name"));
    }

    @Test
    void faixasDeRaridadeDasEspadas() {
        int[] fim = {10, 13, 16, 20, 23, 28, 30, 34};
        Rarity[] r = {Rarity.COMUM, Rarity.INCOMUM, Rarity.RARA, Rarity.EPICA, Rarity.LENDARIA, Rarity.MITICA, Rarity.CELESTIAL, Rarity.SUPREMO_DIVINO};
        int ini = 0;
        for (int i = 0; i < r.length; i++) {
            for (int k = ini; k < fim[i]; k++) assertEquals(r[i], Swords.all().get(k).rarity(), "espada #" + (k + 1));
            ini = fim[i];
        }
    }

    @Test
    void espadasVinculadasAUmaMagiaQueExiste() {
        for (SwordDef s : Swords.all()) if (s.spellId() != null) assertNotNull(Spells.byId(s.spellId()), "espada " + s.name() + " aponta para magia inexistente " + s.spellId());
    }

    // ------------------------------------------------------------------ auras, chefes, dimensoes, armaduras
    @Test
    void onzeAurasSendoNoveEDuasSupremas() throws Exception {
        assertEquals(List.of("Aura do Trovão", "Aura Infernal", "Aura Glacial", "Aura das Sombras", "Aura Celestial", "Aura Espacial",
                "Aura Dracônica", "Aura do Caos", "Aura do Infinito", "Aura Omnipotente", "Aura Nuclear"), nomes(Auras.all(), "name"));
        assertEquals(2, Auras.all().stream().filter(AuraDef::supreme).count());
    }

    @Test
    void oitoChefesComNomesExatos() throws Exception {
        assertEquals(List.of("Rei das Chamas", "Dragão Glacial", "Guardião das Sombras", "Anjo Celestial", "Dragão Cósmico", "Deus do Caos",
                "Deus do Tempo", "Deus Nuclear"), nomes(Bosses.all(), "name"));
    }

    @Test
    void chefesSupremoDivinoTemMultiplasFases() {
        for (BossDef b : Bosses.all()) if (b.supremeDivine()) assertTrue(b.phases() >= 3, b.name() + " precisa de multiplas fases");
        assertTrue(Bosses.all().stream().allMatch(b -> b.phases() >= 2));
    }

    @Test
    void chefesApontamParaDimensaoQueExiste() {
        Set<String> dims = Dimensions.all().stream().map(DimensionDef::id).collect(Collectors.toSet());
        for (BossDef b : Bosses.all()) assertTrue(dims.contains(b.dimensionId()), b.name() + " -> dimensao inexistente " + b.dimensionId());
    }

    @Test
    void onzeDimensoesComNomesEOrdemExatos() throws Exception {
        assertEquals(List.of("Reino Infernal", "Reino Glacial", "Floresta Ancestral", "Abismo Sombrio", "Oceano Perdido", "Reino Celestial",
                "Galáxia Infinita", "Dimensão do Caos", "Reino Dracônico", "Dimensão do Tempo", "Dimensão Nuclear"), nomes(Dimensions.all(), "name"));
        assertEquals(2, Dimensions.all().stream().filter(DimensionDef::supremeDivine).count());
    }

    @Test
    void armadurasNomeadasNoDocumento() {
        List<String> n = ArmorSets.all().stream().map(ArmorSets.ArmorSetDef::name).collect(Collectors.toList());
        for (String e : List.of("Armadura do Trovão", "Armadura Infernal", "Armadura Glacial", "Armadura Celestial", "Armadura Cósmica",
                "Armadura Omnipotente", "Armadura Nuclear")) assertTrue(n.contains(e), "falta " + e);
        assertEquals(List.of("Capacete", "Peitoral", "Calças", "Botas"), Arrays.asList(ArmorSets.PIECES));
    }

    // ------------------------------------------------------------------ ids unicos
    @Test
    void idsSaoUnicosEmCadaCatalogo() {
        assertEquals(28, Spells.all().stream().map(SpellDef::id).distinct().count());
        assertEquals(34, Swords.all().stream().map(SwordDef::id).distinct().count());
        assertEquals(11, Auras.all().stream().map(AuraDef::id).distinct().count());
        assertEquals(8, Bosses.all().stream().map(BossDef::id).distinct().count());
        assertEquals(11, Dimensions.all().stream().map(DimensionDef::id).distinct().count());
    }
}
