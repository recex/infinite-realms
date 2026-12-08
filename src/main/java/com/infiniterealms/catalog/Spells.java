package com.infiniterealms.catalog;

import com.infiniterealms.rarity.Rarity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

import static com.infiniterealms.rarity.Rarity.*;

/**
 * As 28 magias, na ordem e com os nomes EXATOS do documento (secao 2). Nao renomear nem remover: SpellCatalogTest falha se mudar.
 *
 * "supreme" e "passive" so estao preenchidos onde o documento os nomeia (Criacao, Destruicao, Tempo, Nuclear). Nas demais o
 * documento nao define um nome separado: a habilidade suprema e o ultimo ataque da lista e a passiva fica null ate ser definida.
 */
public final class Spells {
    private static final List<SpellDef> ALL = new ArrayList<>();
    private static final Map<String, SpellDef> BY_ID = new LinkedHashMap<>();

    private static void add(String id, String name, Rarity r, Palette p, String supreme, String passive, String... attacks) {
        SpellDef d = new SpellDef(id, name, r, p, List.of(attacks), supreme, passive);
        ALL.add(d);
        BY_ID.put(id, d);
    }

    private static Palette pal(int a, int b, int c) { return new Palette(a, b, c); }

    static {
        // ---------------- COMUNS
        add("fire", "Fogo", COMUM, pal(0xFF5A1F, 0xFFB347, 0xFFE9A0), null, null,
                "Fireball", "Flame Burst", "Fire Dash", "Flame Tornado", "Infernal Dragon");
        add("water", "Água", COMUM, pal(0x2F9BFF, 0x7FD0FF, 0xE0F6FF), null, null,
                "Water Orb", "Water Slash", "Tidal Wave", "Aqua Prison", "Sea Dragon");
        add("lightning", "Raio", COMUM, pal(0xA8D8FF, 0xE8F4FF, 0xFFFFFF), null, null,
                "Thunder Bolt", "Lightning Slash", "Thunder Dash", "Electric Storm", "Thunder Dragon");
        add("wind", "Vento", COMUM, pal(0xDFF7F2, 0xB8E8E0, 0xFFFFFF), null, null,
                "Wind Slash", "Wind Blade", "Wind Dash", "Tornado", "Wind Dragon");
        add("earth", "Terra", COMUM, pal(0xB08A55, 0x7A5C34, 0xE6CFA0), null, null,
                "Earth Smash", "Stone Spikes", "Rock Wall", "Earthquake", "Earth Golem");
        // ---------------- INCOMUNS
        add("ice", "Gelo", INCOMUM, pal(0xA8E8FF, 0xE0F8FF, 0xFFFFFF), null, null,
                "Ice Shard", "Frost Slash", "Frozen Prison", "Blizzard", "Ice Dragon");
        add("nature", "Natureza", INCOMUM, pal(0x4CBF56, 0x8BE07A, 0xD8FFB8), null, null,
                "Nature Roots", "Thorn Shot", "Forest Prison", "Nature Storm", "Forest Guardian");
        add("poison", "Veneno", INCOMUM, pal(0x9BD62A, 0x6A9E1B, 0xDDF58A), null, null,
                "Poison Orb", "Toxic Explosion", "Venom Chains", "Poison Storm", "Venom Serpent");
        // ---------------- RARAS
        add("shadow", "Sombras", RARA, pal(0x6A3FA0, 0x2A1245, 0xB48AF0), null, null,
                "Shadow Slash", "Dark Pierce", "Shadow Dash", "Dark Prison", "Shadow Dragon");
        add("magnetism", "Magnetismo", RARA, pal(0xB6BDC9, 0x6E7686, 0xE4E9F2), null, null,
                "Magnetic Slash", "Metal Rain", "Magnetic Prison", "Gravity Attraction", "Magnetic Cataclysm");
        add("blood", "Sangue", RARA, pal(0xD01F3C, 0x7A0F22, 0xFF7A8E), null, null,
                "Crimson Slash", "Blood Spear", "Crimson Chains", "Blood Dragon", "Blood Moon");
        // ---------------- EPICAS
        add("solar", "Solar", EPICA, pal(0xFFC02E, 0xFF7A1A, 0xFFF1B8), null, null,
                "Solar Slash", "Sun Beam", "Solar Wings", "Solar Phoenix", "Supernova");
        add("lunar", "Lunar", EPICA, pal(0xC7D2FF, 0x7E8BD6, 0xF3F6FF), null, null,
                "Moon Slash", "Lunar Eclipse", "Moonlight Spears", "Moon Dragon", "Moonfall");
        add("space", "Espacial", EPICA, pal(0x5B4BFF, 0x1B1450, 0xB6A8FF), null, null,
                "Cosmic Slash", "Space Rift", "Starfall", "Dimension Dash", "Galaxy Dragon");
        add("draconic", "Dracônica", EPICA, pal(0xE0521A, 0x8F1F0A, 0xFFB070), null, null,
                "Dragon Slash", "Dragon Claw", "Dragon Breath", "Dragon Wings", "Dragon Summon");
        // ---------------- LENDARIAS
        add("gravity", "Gravitacional", LENDARIA, pal(0xB04BFF, 0x3A0F66, 0xE2B0FF), null, null,
                "Gravity Slash", "Singularity", "Meteor Collapse", "Gravity Prison", "Black Hole Dragon", "World Pressure");
        add("crystal", "Cristalina", LENDARIA, pal(0x7FF0E6, 0xC8FFFA, 0xFFFFFF), null, null,
                "Crystal Slash", "Crystal Spikes", "Crystal Prison", "Crystal Rain", "Crystal Guardian");
        add("chaos", "Caótica", LENDARIA, pal(0xFF2E93, 0x7A00FF, 0xFFD0F0), null, null,
                "Chaos Slash", "Reality Break", "Chaos Chains", "Chaos Storm", "Chaos Dragon");
        // ---------------- MITICAS
        add("void", "Vazio", MITICA, pal(0x4B1A8F, 0x0A0014, 0xA77BFF), null, null,
                "Void Slash", "Void Portal", "Abyss Hands", "Void Chains", "Void Dragon", "Dimension Collapse", "Abyssal Explosion");
        add("cosmic", "Cósmica", MITICA, pal(0x6C7BFF, 0x241B63, 0xE8E6FF), null, null,
                "Star Slash", "Galaxy Explosion", "Cosmic Spears", "Nebula Storm", "Star Dragon", "Supernova", "Cosmic Annihilation");
        add("spirit", "Espiritual", MITICA, pal(0x7FE3FF, 0x2A7A99, 0xE6FBFF), null, null,
                "Spirit Slash", "Soul Chains", "Phantom Blade", "Spirit Wolves", "Guardian Spirit", "Soul Storm", "Spirit Cataclysm");
        add("divine", "Divina", MITICA, pal(0xFFE27A, 0xFFFFFF, 0xFFF8D6), null, null,
                "Divine Slash", "Holy Judgment", "Heavenly Spears", "Angel Wings", "Divine Dragon", "Heaven's Wrath", "God's Destruction");
        add("ancient_dragon", "Dracônica Ancestral", MITICA, pal(0xC2310F, 0x5A0F05, 0xFF9A55), null, null,
                "Dragon Soul", "Primordial Claw", "Dragon Breath", "Ancient Roar", "Dragon Army", "Worldbreaker Dragon", "Primordial Cataclysm");
        add("fate", "Destino", MITICA, pal(0xE6B84A, 0x6B4A0F, 0xFFF0C2), null, null,
                "Fate Slash", "Destiny Mark", "Fate Chains", "Future Sight", "Final Judgment", "Destiny Storm", "Fate Collapse");
        // ---------------- CELESTIAIS
        add("creation", "Creation — Criação", CELESTIAL, pal(0xFFFFFF, 0x8FF4FF, 0xFFF3B0), "Creation God", null,
                "Creation Slash", "Genesis Spear", "World Builder", "Celestial Wings", "Star Genesis", "Divine Creation", "Genesis Collapse");
        add("destruction", "Destruction — Destruição", CELESTIAL, pal(0x2B0A3D, 0xFF2E5C, 0xFFB0C4), "Destruction God", null,
                "Annihilation Slash", "World Breaker", "Ruin Spears", "Dark Singularity", "Apocalypse Dragon", "Reality Rupture", "Absolute Destruction");
        // ---------------- SUPREMO DIVINO
        // TEMPO: tudo VERDE (esmeralda e neon). Nenhum amarelo/azul puro na paleta de efeitos.
        add("time", "Omnipotente — Tempo", SUPREMO_DIVINO, pal(0x10B060, 0x39FF88, 0xD6FFE8), "Omnipotent God", "Omnipotent Authority",
                "Temporal Slash", "Time Stop", "Time Reversal", "Chrono Dash", "Time Dragon", "Timeline Break", "Eternal Prison", "Time Dominion");
        // NUCLEAR: tudo AMARELO (neon, dourado, branco). Sem verde.
        add("nuclear", "Nuclear", SUPREMO_DIVINO, pal(0xFFE600, 0xFFC400, 0xFFFFFF), "Nuclear God", "Nuclear Authority",
                "Nuclear Slash", "Nuclear Beam", "Radiation Field", "Nuclear Rain", "Nuclear Explosion", "Nuclear Dragon", "Core Meltdown", "World Detonation");
    }

    private Spells() {}

    public static List<SpellDef> all() { return Collections.unmodifiableList(ALL); }
    public static SpellDef byId(String id) { return BY_ID.get(id); }
    public static List<SpellDef> ofRarity(Rarity r) {
        List<SpellDef> out = new ArrayList<>();
        for (SpellDef d : ALL) if (d.rarity() == r) out.add(d);
        return out;
    }
}
