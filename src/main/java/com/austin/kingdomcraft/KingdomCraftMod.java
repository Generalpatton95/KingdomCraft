package com.austin.kingdomcraft;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(KingdomCraftMod.MODID)
public class KingdomCraftMod {
    public static final String MODID = "kingdomcraft";
    private static final Logger LOGGER = LogUtils.getLogger();

    public KingdomCraftMod() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("KingdomCraft initialized!");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("KingdomCraft common setup complete.");
    }
}
