package com.mumu17.mekanismenchantablemekasuit.mixin.mekanism;

import com.llamalad7.mixinextras.sugar.Local;
import com.mumu17.mekanismenchantablemekasuit.content.gear.mekasuit.ModuleEnchantmentUnit;
import com.mumu17.mekanismenchantablemekasuit.registries.MEMModules;
import mekanism.common.inventory.slot.InputInventorySlot;
import mekanism.common.tile.TileEntityModificationStation;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(TileEntityModificationStation.class)
public class TileEntityModificationStationMixin {
    @Shadow(remap = false)
    InputInventorySlot moduleSlot;

    @Inject(method = "onUpdateServer", at = @At(value = "INVOKE", target = "Lmekanism/common/content/gear/IModuleContainerItem;addModule(Lnet/minecraft/world/item/ItemStack;Lmekanism/api/gear/ModuleData;)V"), remap = false)
    public void onUpdateServer(CallbackInfo ci, @Local(name = "stack")ItemStack stack) {
        ItemStack moduleItem = moduleSlot.getStack();
        if (stack.isEmpty()) {
            return;
        }

        if (moduleItem.getDescriptionId().equals(MEMModules.POWERED_ENCHANTMENT_UNIT.get().getItemProvider().getItemStack().getDescriptionId())) {
            Map<Enchantment, Integer> enchantments = moduleItem.getAllEnchantments();
            if (enchantments.isEmpty()) {
                return;
            }
            Enchantment enchantment = enchantments.keySet().stream()
                    .findFirst()
                    .orElse(null); // Default to Unbreaking if no other enchantment is found
            int level = enchantments.getOrDefault(enchantment, 1);
            CompoundTag tags = new CompoundTag();
            tags.putInt(enchantment.getDescriptionId(), level);
            stack.getOrCreateTag().put(ModuleEnchantmentUnit.ENCHANTMENT_TEMP_TAG, tags);
        }
    }
}
