package com.infiniterealms.catalog;

import com.infiniterealms.rarity.Rarity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.infiniterealms.rarity.Rarity.*;

/**
 * As 11 dimensoes (secao 7), na ordem do documento. Tempo = verde e dourado. Nuclear = amarelo, dourado e branco.
 * Os requisitos de raridade para abrir cada portal sao uma proposta de progressao (o documento pede "requisitos para dimensoes"
 * mas nao os define).
 */
public final class Dimensions {
    private static final List<DimensionDef> ALL = new ArrayList<>();

    private static void add(String id, String name, int a, int b, int c, Rarity req, boolean supreme) {
        ALL.add(new DimensionDef(id, name, new Palette(a, b, c), req, supreme));
    }

    static {
        add("infernal", "Reino Infernal", 0xFF5A1F, 0x7A1208, 0xFFB347, COMUM, false);
        add("glacial", "Reino Glacial", 0xA8E8FF, 0x2A6A99, 0xFFFFFF, INCOMUM, false);
        add("ancient_forest", "Floresta Ancestral", 0x4CBF56, 0x1B5A22, 0xD8FFB8, INCOMUM, false);
        add("abyss", "Abismo Sombrio", 0x6A3FA0, 0x0A0014, 0xB48AF0, RARA, false);
        add("lost_ocean", "Oceano Perdido", 0x2F9BFF, 0x0A2A66, 0xE0F6FF, RARA, false);
        add("celestial", "Reino Celestial", 0xFFF3B0, 0x8FF4FF, 0xFFFFFF, EPICA, false);
        add("galaxy", "Galáxia Infinita", 0x5B4BFF, 0x0B0830, 0xB6A8FF, LENDARIA, false);
        add("chaos", "Dimensão do Caos", 0xFF2E93, 0x2A0040, 0xFFD0F0, LENDARIA, false);
        add("draconic", "Reino Dracônico", 0xE0521A, 0x4A0F05, 0xFFB070, MITICA, false);
        add("time", "Dimensão do Tempo", 0x10B060, 0xFFC400, 0xD6FFE8, SUPREMO_DIVINO, true);
        add("nuclear", "Dimensão Nuclear", 0xFFE600, 0xFFC400, 0xFFFFFF, SUPREMO_DIVINO, true);
    }

    private Dimensions() {}

    public static List<DimensionDef> all() { return Collections.unmodifiableList(ALL); }
}
