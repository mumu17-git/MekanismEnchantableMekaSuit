package com.mumu17.mekanismenchantablemekasuit;

import com.mojang.logging.LogUtils;
import com.mumu17.mekanismenchantablemekasuit.config.MEMModConfig;
import com.mumu17.mekanismenchantablemekasuit.event.EnchantmentEvent;
import com.mumu17.mekanismenchantablemekasuit.registries.MEMCreativeTabs;
import com.mumu17.mekanismenchantablemekasuit.registries.MEMItems;
import com.mumu17.mekanismenchantablemekasuit.registries.MEMModules;
import mekanism.api.MekanismIMC;
import mekanism.common.Mekanism;
import mekanism.common.content.gear.ModuleHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent;
import net.minecraftforge.fml.event.lifecycle.InterModProcessEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(MEM.MODID)
public class MEM {

    public static final String MODID = "enchantablemekasuit";
    public static final String MOD_NAME = "MekanismEnchantableMekaSuit";
    public static final Logger LOGGER = LogUtils.getLogger();


    public MEM() {
        MEMConfig.registerConfigs(ModLoadingContext.get());
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::onConfigLoad);
        modEventBus.addListener(this::imcQueue);
        modEventBus.addListener(this::imcHandle);
        MEMItems.ITEMS.register(modEventBus);
        MEMModules.MODULES.register(modEventBus);
        MEMCreativeTabs.TABS.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(EnchantmentEvent.class);
    }

    public static ResourceLocation rl(String path) {
        return new ResourceLocation(MODID, path);
    }

    private void imcQueue(InterModEnqueueEvent event) {
        Mekanism.hooks.sendIMCMessages(event);
        MekanismIMC.addModulesToAll(MEMModules.POWERED_ENCHANTMENT_UNIT);
    }

    private void imcHandle(InterModProcessEvent event) {
        ModuleHelper.get().processIMC(event);
    }

    private void onConfigLoad(ModConfigEvent configEvent) {
        ModConfig config = configEvent.getConfig();
        if (config.getModId().equals(MODID) && config instanceof MEMModConfig mekConfig) {
            mekConfig.clearCache(configEvent);
        }
    }
}
