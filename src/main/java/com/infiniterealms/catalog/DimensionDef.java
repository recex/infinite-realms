package com.infiniterealms.catalog;

import com.infiniterealms.rarity.Rarity;

/** Dimensao. requiredRarity = menor raridade de magia exigida para abrir o portal. */
public record DimensionDef(String id, String name, Palette palette, Rarity requiredRarity, boolean supremeDivine) {}
