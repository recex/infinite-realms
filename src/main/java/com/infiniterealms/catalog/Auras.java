package com.infiniterealms.catalog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** As 11 auras (secao 5): 9 principais + 2 supremas. Omnipotente = VERDE, Nuclear = AMARELO. */
public final class Auras {
    private static final List<AuraDef> ALL = new ArrayList<>();

    private static void add(String id, String name, int a, int b, int c, boolean supreme) {
        ALL.add(new AuraDef(id, name, new Palette(a, b, c), supreme));
    }

    static {
        add("thunder", "Aura do Trovão", 0xA8D8FF, 0xE8F4FF, 0xFFFFFF, false);
        add("infernal", "Aura Infernal", 0xFF5A1F, 0xFFB347, 0xFFE9A0, false);
        add("glacial", "Aura Glacial", 0xA8E8FF, 0xE0F8FF, 0xFFFFFF, false);
        add("shadows", "Aura das Sombras", 0x6A3FA0, 0x2A1245, 0xB48AF0, false);
        add("celestial", "Aura Celestial", 0x8FF4FF, 0xFFFFFF, 0xFFF3B0, false);
        add("space", "Aura Espacial", 0x5B4BFF, 0x1B1450, 0xB6A8FF, false);
        add("draconic", "Aura Dracônica", 0xE0521A, 0x8F1F0A, 0xFFB070, false);
        add("chaos", "Aura do Caos", 0xFF2E93, 0x7A00FF, 0xFFD0F0, false);
        add("infinity", "Aura do Infinito", 0xFFFFFF, 0x6C7BFF, 0xE8E6FF, false);
        add("omnipotent", "Aura Omnipotente", 0x10B060, 0x39FF88, 0xD6FFE8, true);
        add("nuclear", "Aura Nuclear", 0xFFE600, 0xFFC400, 0xFFFFFF, true);
    }

    private Auras() {}

    public static List<AuraDef> all() { return Collections.unmodifiableList(ALL); }
}
