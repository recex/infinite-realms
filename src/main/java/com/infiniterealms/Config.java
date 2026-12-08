package com.infiniterealms;

import net.minecraftforge.common.ForgeConfigSpec;

/** Configuracao comum (servidor e cliente leem igual). */
public final class Config {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue ABILITIES_HURT_PLAYERS;
    public static final ForgeConfigSpec.BooleanValue BLOCK_DAMAGE;
    public static final ForgeConfigSpec.DoubleValue DAMAGE_SCALE;
    public static final ForgeConfigSpec.IntValue MAX_PARTICLES_PER_EFFECT;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        b.push("combate");
        ABILITIES_HURT_PLAYERS = b.comment("Habilidades causam dano em outros jogadores (PvP).").define("abilitiesHurtPlayers", false);
        BLOCK_DAMAGE = b.comment("Habilidades destroem blocos do mundo.").define("blockDamage", false);
        DAMAGE_SCALE = b.comment("Multiplicador global de dano das habilidades.").defineInRange("damageScale", 1.0, 0.1, 10.0);
        b.pop();
        b.push("desempenho");
        MAX_PARTICLES_PER_EFFECT = b.comment("Limite de particulas por efeito (protege o FPS).").defineInRange("maxParticlesPerEffect", 120, 10, 1000);
        b.pop();
        SPEC = b.build();
    }

    private Config() {}
}
