package com.infiniterealms;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

import com.infiniterealms.catalog.Auras;
import com.infiniterealms.catalog.Bosses;
import com.infiniterealms.catalog.Dimensions;
import com.infiniterealms.catalog.Spells;
import com.infiniterealms.catalog.Swords;

/** Entrypoint do INFINITE REALMS. Cada sistema vive no seu pacote (rarity, catalog, spell, sword, armor, aura, boss, dimension, progression). */
@Mod(InfiniteRealms.MODID)
public class InfiniteRealms {
    public static final String MODID = "infiniterealms";
    public static final Logger LOGGER = LogUtils.getLogger();

    public InfiniteRealms() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::setup);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void setup(FMLCommonSetupEvent e) {
        LOGGER.info("Infinite Realms carregado: {} magias, {} espadas, {} auras, {} chefes, {} dimensoes",
                Spells.all().size(), Swords.all().size(), Auras.all().size(), Bosses.all().size(), Dimensions.all().size());
    }
}
