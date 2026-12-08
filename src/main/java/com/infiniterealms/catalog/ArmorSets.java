package com.infiniterealms.catalog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Conjuntos de armadura (secao 4). O documento nomeia 7 exemplos (Trovao, Infernal, Glacial, Celestial, Cosmica, Omnipotente,
 * Nuclear) e pede "conjuntos elementais e de raridades superiores" sem listar todos; aqui estao os 7 nomeados. Cada conjunto tem
 * 4 pecas: capacete, peitoral, calcas, botas.
 */
public final class ArmorSets {
    public record ArmorSetDef(String id, String name, Palette palette) {}

    private static final List<ArmorSetDef> ALL = new ArrayList<>();

    private static void add(String id, String name, int a, int b, int c) { ALL.add(new ArmorSetDef(id, name, new Palette(a, b, c))); }

    static {
        add("thunder", "Armadura do Trovão", 0xA8D8FF, 0xE8F4FF, 0xFFFFFF);
        add("infernal", "Armadura Infernal", 0xFF5A1F, 0xFFB347, 0xFFE9A0);
        add("glacial", "Armadura Glacial", 0xA8E8FF, 0xE0F8FF, 0xFFFFFF);
        add("celestial", "Armadura Celestial", 0x8FF4FF, 0xFFFFFF, 0xFFF3B0);
        add("cosmic", "Armadura Cósmica", 0x6C7BFF, 0x241B63, 0xE8E6FF);
        add("omnipotent", "Armadura Omnipotente", 0x10B060, 0x39FF88, 0xD6FFE8);
        add("nuclear", "Armadura Nuclear", 0xFFE600, 0xFFC400, 0xFFFFFF);
    }

    private ArmorSets() {}

    public static List<ArmorSetDef> all() { return Collections.unmodifiableList(ALL); }
    public static final String[] PIECES = {"Capacete", "Peitoral", "Calças", "Botas"};
}
