package com.infiniterealms.progression;

/**
 * Curva de experiencia. O jogador comeca fraco e evolui gradualmente (documento, secao 8). Nivel maximo 100.
 * xpToNext(n) = XP necessario para ir do nivel n para o n+1. Cresce de forma suave (polinomio) para o inicio ser rapido
 * e o fim exigir dedicacao, sem explodir como uma exponencial.
 */
public final class XpCurve {
    public static final int MAX_LEVEL = 100;

    private XpCurve() {}

    public static long xpToNext(int level) {
        if (level < 1) throw new IllegalArgumentException("nivel < 1");
        if (level >= MAX_LEVEL) return Long.MAX_VALUE;
        return Math.round(50.0 + 22.0 * level + 1.6 * level * level);
    }

    /** XP total acumulado para ALCANCAR o nivel dado (nivel 1 = 0). */
    public static long totalXpForLevel(int level) {
        long s = 0;
        for (int l = 1; l < Math.min(level, MAX_LEVEL); l++) s += xpToNext(l);
        return s;
    }

    /** Nivel correspondente a uma quantidade total de XP. */
    public static int levelForTotalXp(long totalXp) {
        int level = 1;
        long rest = totalXp;
        while (level < MAX_LEVEL && rest >= xpToNext(level)) { rest -= xpToNext(level); level++; }
        return level;
    }
}
