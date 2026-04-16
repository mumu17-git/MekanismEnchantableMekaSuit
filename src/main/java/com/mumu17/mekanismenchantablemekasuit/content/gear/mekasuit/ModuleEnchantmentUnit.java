package com.mumu17.mekanismenchantablemekasuit.content.gear.mekasuit;

import com.mumu17.mekanismenchantablemekasuit.MEM;
import com.mumu17.mekanismenchantablemekasuit.MEMConfig;
import com.mumu17.mekanismenchantablemekasuit.MEMLang;
import mekanism.api.annotations.NothingNullByDefault;
import mekanism.api.gear.ICustomModule;
import mekanism.api.gear.IModule;
import mekanism.api.gear.config.IModuleConfigItem;
import mekanism.api.gear.config.ModuleConfigItemCreator;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Set;
import java.util.stream.StreamSupport;

@NothingNullByDefault
public class ModuleEnchantmentUnit implements ICustomModule<ModuleEnchantmentUnit> {

    public static final int ENCHANTMENT_STACKS = 6;
    public static final String ENCHANTMENTS_TAG = MEM.MODID+":enchantments";
    public static final String ENCHANTMENT_TEMP_TAG = MEM.MODID+":enchantment_temp";

    @Nullable
    private IModuleConfigItem<Boolean> enchantmentUnit;

    @Override
    public void init(IModule<ModuleEnchantmentUnit> module, ModuleConfigItemCreator configItemCreator) {
        enchantmentUnit = configItemCreator.createDisableableConfigItem("enchantment_unit", MEMLang.MODULE_ENCHANTMENT_UNIT, true, () -> module.getInstalledCount() >= ENCHANTMENT_STACKS);
    }

    @Override
    public void tickServer(IModule<ModuleEnchantmentUnit> module, Player player) {
        module.useEnergy(player, MEMConfig.gear.mekaSuitEnergyUsageEnchantmentUnit.get());

    }

    @Override
    public void onAdded(IModule<ModuleEnchantmentUnit> module, boolean first) {
        CompoundTag tags = module.getContainer().getOrCreateTag();
        if (tags.contains(ENCHANTMENT_TEMP_TAG)) {
            CompoundTag tag0 = tags.getCompound(ENCHANTMENT_TEMP_TAG);
            Set<String> enchantments = tag0.getAllKeys();
            String enchantmentId = enchantments.stream()
                    .findFirst()
                    .orElse(null); // Default to Unbreaking if no other enchantment is found
            if (enchantmentId != null) {
                Enchantment enchantment = getEnchantmentByDescriptionId(enchantmentId);
                int level = tag0.getInt(enchantmentId);
                if (enchantment != null) {
                    module.getContainer().enchant(enchantment, level);
                    CompoundTag tag1 = tags.getCompound(ENCHANTMENTS_TAG);
                    tag1.putInt(enchantment.getDescriptionId(), level);
                    module.getContainer().getOrCreateTag().put(ENCHANTMENTS_TAG, tag1);
                }
            }
            module.getContainer().getOrCreateTag().remove(ENCHANTMENT_TEMP_TAG);
        }
    }

    @Override
    public void onRemoved(IModule<ModuleEnchantmentUnit> module, boolean last) {
        CompoundTag tags = module.getContainer().getOrCreateTag().getCompound(ENCHANTMENTS_TAG);
        if (!tags.isEmpty()) {
            Set<String> enchantments = tags.getAllKeys();
            String enchantmentId = enchantments.stream()
                    .findFirst()
                    .orElse(null); // Default to Unbreaking if no other enchantmentId is found
            if (enchantmentId != null) {
                Map<Enchantment, Integer> enchantmentMap = module.getContainer().getAllEnchantments();
                Enchantment enchantmentObj = getEnchantmentByDescriptionId(enchantmentId);
                if (enchantmentObj != null && enchantmentMap.containsKey(enchantmentObj)) {
                    tags.remove(enchantmentId);
                    module.getContainer().getOrCreateTag().put(ENCHANTMENTS_TAG, tags);
                    enchantmentMap.remove(enchantmentObj);
                    EnchantmentHelper.setEnchantments(enchantmentMap, module.getContainer());
                }
            }
        }
    }

    @Nullable
    public static Enchantment getEnchantmentByDescriptionId(String descriptionId) {
        return StreamSupport.stream(BuiltInRegistries.ENCHANTMENT.spliterator(), false)
                .filter(e -> e.getDescriptionId().equals(descriptionId))
                .findFirst()
                .orElse(null);
    }

}
