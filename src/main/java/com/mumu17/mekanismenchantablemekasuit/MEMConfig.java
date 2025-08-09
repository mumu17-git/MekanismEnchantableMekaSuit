package com.mumu17.mekanismenchantablemekasuit;

import com.mumu17.mekanismenchantablemekasuit.config.GearConfig;
import com.mumu17.mekanismenchantablemekasuit.config.MEMConfigHelper;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModLoadingContext;

public class MEMConfig {

    private MEMConfig() {
    }

    public static final GearConfig gear = new GearConfig();

    public static void registerConfigs(ModLoadingContext modLoadingContext) {
        ModContainer modContainer = modLoadingContext.getContainer();
        MEMConfigHelper.registerConfig(modContainer, gear);
    }
}
