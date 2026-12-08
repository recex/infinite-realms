package com.infiniterealms.catalog;

import com.infiniterealms.rarity.Rarity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.infiniterealms.rarity.Rarity.*;

/**
 * As 34 espadas, na ordem e com os nomes EXATOS do documento (secao 3).
 *
 * ATENCAO a uma peculiaridade do documento: o titulo diz "Espadas Comuns" mas lista 10 espadas com temas de varias raridades
 * (Celestial, Gravitacional, Dracônica...). A raridade e a lista foram mantidas exatamente como escritas.
 */
public final class Swords {
    private static final List<SwordDef> ALL = new ArrayList<>();

    private static void add(String id, String name, Rarity r, String spellId) { ALL.add(new SwordDef(id, name, r, spellId)); }

    static {
        // ---- Comuns
        add("thunder", "Espada do Trovão", COMUM, "lightning");
        add("infernal", "Espada Infernal", COMUM, "fire");
        add("glacial", "Espada Glacial", COMUM, "ice");
        add("shadows", "Espada das Sombras", COMUM, "shadow");
        add("celestial", "Espada Celestial", COMUM, "divine");
        add("gravitational", "Espada Gravitacional", COMUM, "gravity");
        add("draconic", "Espada Dracônica", COMUM, "draconic");
        add("space", "Espada Espacial", COMUM, "space");
        add("chaos", "Espada do Caos", COMUM, "chaos");
        add("destiny", "Espada do Destino", COMUM, "fate");
        // ---- Incomuns
        add("ocean", "Espada do Oceano", INCOMUM, "water");
        add("venom", "Espada Venenosa", INCOMUM, "poison");
        add("nature", "Espada da Natureza", INCOMUM, "nature");
        // ---- Raras
        add("crimson", "Espada Carmesim", RARA, "blood");
        add("magnetic", "Espada Magnética", RARA, "magnetism");
        add("crystalline", "Espada Cristalina", RARA, "crystal");
        // ---- Epicas
        add("solar", "Espada Solar", EPICA, "solar");
        add("lunar", "Espada Lunar", EPICA, "lunar");
        add("galactic", "Espada Galáctica", EPICA, "space");
        add("ancient_draconic", "Espada Dracônica Ancestral", EPICA, "ancient_dragon");
        // ---- Lendarias
        add("gravity_collapse", "Espada do Colapso Gravitacional", LENDARIA, "gravity");
        add("void", "Espada do Vazio", LENDARIA, "void");
        add("destruction", "Espada da Destruição", LENDARIA, "destruction");
        // ---- Miticas
        add("cosmic", "Espada Cósmica", MITICA, "cosmic");
        add("divine", "Espada Divina", MITICA, "divine");
        add("spiritual", "Espada Espiritual", MITICA, "spirit");
        add("primordial_dragon", "Espada do Dragão Primordial", MITICA, "ancient_dragon");
        add("creation", "Espada da Criação", MITICA, "creation");
        // ---- Celestiais
        add("annihilation", "Espada da Aniquilação", CELESTIAL, "destruction");
        add("eternity", "Espada da Eternidade", CELESTIAL, null);
        // ---- Supremo Divino
        add("nuclear", "Espada Nuclear", SUPREMO_DIVINO, "nuclear");
        add("omnipotent", "Espada Omnipotente", SUPREMO_DIVINO, "time");
        add("infinity", "Espada do Infinito", SUPREMO_DIVINO, null);
        add("reality", "Espada da Realidade", SUPREMO_DIVINO, null);
    }

    private Swords() {}

    public static List<SwordDef> all() { return Collections.unmodifiableList(ALL); }
}
