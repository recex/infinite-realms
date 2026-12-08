package com.infiniterealms.catalog;

/**
 * Paleta de cores de uma magia/aura/dimensao. Todas as cores de efeito de uma entidade saem daqui, entao e possivel
 * VERIFICAR por teste que o Tempo so usa verde e o Nuclear so usa amarelo (regra 5 do documento).
 */
public record Palette(int primary, int secondary, int glow) {

    public int[] all() { return new int[]{primary, secondary, glow}; }

    public static float[] hsv(int rgb) {
        float r = ((rgb >> 16) & 255) / 255f, g = ((rgb >> 8) & 255) / 255f, b = (rgb & 255) / 255f;
        float max = Math.max(r, Math.max(g, b)), min = Math.min(r, Math.min(g, b)), d = max - min;
        float h;
        if (d == 0) h = 0;
        else if (max == r) h = 60f * (((g - b) / d) % 6);
        else if (max == g) h = 60f * (((b - r) / d) + 2);
        else h = 60f * (((r - g) / d) + 4);
        if (h < 0) h += 360f;
        return new float[]{h, max == 0 ? 0 : d / max, max};
    }

    /** Matiz em graus (0-360). */
    public static float hue(int rgb) { return hsv(rgb)[0]; }
    public static float saturation(int rgb) { return hsv(rgb)[1]; }
    public static float value(int rgb) { return hsv(rgb)[2]; }

    /** Branco/cinza claro (sem matiz): permitido como brilho nas paletas verde e amarela. */
    public static boolean isNeutral(int rgb) { return saturation(rgb) < 0.12f; }

    /** Verde: matiz entre 80 e 170 graus, ou neutro. */
    public static boolean isGreenish(int rgb) {
        float h = hue(rgb);
        return isNeutral(rgb) || (h >= 80f && h <= 170f);
    }

    /** Dourado/amarelo: matiz entre 38 e 65 graus (amarelo-ouro a amarelo-limao), ou neutro. Verde puro (>=80) NAO vale. */
    public static boolean isYellowish(int rgb) {
        float h = hue(rgb);
        return isNeutral(rgb) || (h >= 38f && h <= 65f);
    }
}
