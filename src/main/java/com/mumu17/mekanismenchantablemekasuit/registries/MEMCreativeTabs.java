package com.mumu17.mekanismenchantablemekasuit.registries;

import com.mumu17.mekanismenchantablemekasuit.MEM;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class MEMCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MEM.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(MEMItems.MODULE_POWERED_ENCHANTMENT_UNIT.get()))
                    .title(Component.translatable("itemGroup."+MEM.MODID+".main"))
                    .displayItems((params, output) -> {
                        output.accept(MEMItems.MODULE_POWERED_ENCHANTMENT_UNIT.get());
                    })
                    .build()
    );
}
