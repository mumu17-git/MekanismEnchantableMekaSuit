package com.mumu17.mekanismenchantablemekasuit.config;

import com.mumu17.mekanismenchantablemekasuit.MEM;
import mekanism.common.config.IMekanismConfig;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.loading.FMLPaths;

import java.nio.file.Path;

public class MEMConfigHelper {
    private MEMConfigHelper() {
    }

    public static final Path CONFIG_DIR = FMLPaths.getOrCreateGameRelativePath(FMLPaths.CONFIGDIR.get().resolve(MEM.MOD_NAME));

    public static void registerConfig(ModContainer modContainer, IMekanismConfig config) {
        MEMModConfig modConfig = new MEMModConfig(modContainer, config);
        if (config.addToContainer()) {
            modContainer.addConfig(modConfig);
        }
    }
}
