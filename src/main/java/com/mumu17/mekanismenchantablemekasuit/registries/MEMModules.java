package com.mumu17.mekanismenchantablemekasuit.registries;

import com.mumu17.mekanismenchantablemekasuit.MEM;
import com.mumu17.mekanismenchantablemekasuit.content.gear.mekasuit.ModuleEnchantmentUnit;
import mekanism.common.registration.impl.ModuleDeferredRegister;
import mekanism.common.registration.impl.ModuleRegistryObject;
import net.minecraft.world.item.Rarity;

@SuppressWarnings({"Convert2MethodRef", "FunctionalExpressionCanBeFolded"})
public class MEMModules {

    private MEMModules() {
    }

    public static final ModuleDeferredRegister MODULES = new ModuleDeferredRegister(MEM.MODID);

    public static final ModuleRegistryObject<ModuleEnchantmentUnit> POWERED_ENCHANTMENT_UNIT = MODULES.register("powered_enchantment_unit",
            ModuleEnchantmentUnit::new, () -> MEMItems.MODULE_POWERED_ENCHANTMENT_UNIT.get().asItem(), builder -> builder.maxStackSize(6).rarity(Rarity.RARE));
}
