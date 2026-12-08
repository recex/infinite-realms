package com.infiniterealms.rarity;

/**
 * As 8 raridades, na ordem exata do documento. A ordem do enum E a progressao (ordinal = nivel de poder base).
 * Java puro (sem Minecraft) para ser testavel e reutilizavel por todos os modulos.
 */
public enum Rarity {
    COMUM("Comum", 0xB0B0B0, 1, 1.00, 0, "Qualquer jogador comeca aqui."),
    INCOMUM("Incomum", 0x55E05A, 2, 1.35, 5, "Nivel 5 ou um spin com sorte."),
    RARA("Rara", 0x4D9CFF, 3, 1.80, 12, "Nivel 12 e a dimensao do Reino Glacial."),
    EPICA("Épica", 0xB452FF, 4, 2.50, 22, "Nivel 22 e derrotar um chefe Raro."),
    LENDARIA("Lendária", 0xFFA11A, 5, 3.50, 35, "Nivel 35 e derrotar um chefe Epico."),
    MITICA("Mítica", 0xFF3B5C, 6, 5.00, 50, "Nivel 50 e derrotar um chefe Lendario."),
    CELESTIAL("Celestial", 0x8FF4FF, 7, 8.00, 70, "Nivel 70 e a Aniquilacao de um chefe Mitico."),
    SUPREMO_DIVINO("Supremo Divino", 0xFFF3B0, 8, 14.00, 90, "Nivel 90 e todos os chefes anteriores derrotados.");

    public final String displayName;
    /** Cor ARGB sem alfa (0xRRGGBB). */
    public final int color;
    /** Nivel de poder: 1 a 8. */
    public final int tier;
    /** Multiplicador de dano base aplicado aos golpes dessa raridade. */
    public final double damageMultiplier;
    /** Nivel minimo do jogador para obter/usar. */
    public final int requiredLevel;
    /** Texto de requisito de obtencao mostrado na interface. */
    public final String requirement;

    Rarity(String displayName, int color, int tier, double damageMultiplier, int requiredLevel, String requirement) {
        this.displayName = displayName;
        this.color = color;
        this.tier = tier;
        this.damageMultiplier = damageMultiplier;
        this.requiredLevel = requiredLevel;
        this.requirement = requirement;
    }

    /** Peso relativo no sorteio de spins: quanto mais rara, muito menor. */
    public double spinWeight() {
        return switch (this) {
            case COMUM -> 50.0;
            case INCOMUM -> 24.0;
            case RARA -> 12.0;
            case EPICA -> 7.0;
            case LENDARIA -> 3.5;
            case MITICA -> 1.8;
            case CELESTIAL -> 0.6;
            case SUPREMO_DIVINO -> 0.1;
        };
    }

    /** Densidade de particulas por tick (efeito visual cresce com a raridade). */
    public int particleDensity() { return 2 + tier * 3; }

    public boolean atLeast(Rarity other) { return this.ordinal() >= other.ordinal(); }

    public static Rarity byTier(int tier) {
        for (Rarity r : values()) if (r.tier == tier) return r;
        throw new IllegalArgumentException("tier invalido: " + tier);
    }
}
