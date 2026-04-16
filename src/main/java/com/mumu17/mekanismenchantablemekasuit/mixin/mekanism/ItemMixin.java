package com.mumu17.mekanismenchantablemekasuit.mixin.mekanism;


import com.mumu17.mekanismenchantablemekasuit.MEM;
import com.mumu17.mekanismenchantablemekasuit.registries.MEMItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class ItemMixin {

    @Inject(method = "isEnchantable", at = @At("HEAD"), cancellable = true)
    public void isEnchantable(ItemStack p_41456_, CallbackInfoReturnable<Boolean> cir) {

        Item item = (Item)(Object) this;
        if (item == null) return;
        MEM.LOGGER.debug("ItemId: {}", item.getDescriptionId());
        if (item.getDescriptionId().equals(MEMItems.MODULE_POWERED_ENCHANTMENT_UNIT.get().asItem().getDescriptionId())) {
            MEM.LOGGER.debug("ItemStack DisplayName: {}", item.getDescriptionId());
            cir.setReturnValue(true);
            cir.cancel();
        }
    }


}
