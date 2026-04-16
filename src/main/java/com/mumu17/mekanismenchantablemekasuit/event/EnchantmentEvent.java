package com.mumu17.mekanismenchantablemekasuit.event;

import com.mumu17.mekanismenchantablemekasuit.MEM;
import com.mumu17.mekanismenchantablemekasuit.registries.MEMItems;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;

@Mod.EventBusSubscriber(modid = MEM.MODID)
public class EnchantmentEvent {

    @SubscribeEvent
    public static void onAnvilUpdate(AnvilUpdateEvent event) {
        ItemStack left = event.getLeft();
        ItemStack right = event.getRight();

        // 右がエンチャント本、左は本以外
        if (right.getItem() == Items.ENCHANTED_BOOK && left.getItem() == MEMItems.MODULE_POWERED_ENCHANTMENT_UNIT.get()) {

            Map<Enchantment, Integer> enchRight = EnchantmentHelper.getEnchantments(right);

            // 出力は左アイテムのコピー
            ItemStack output = left.copy();

            // 本のエンチャントを左アイテムに適用
            enchRight.forEach(output::enchant);

            event.setOutput(output);
            event.setCost(3);          // XP コスト
            event.setMaterialCost(1);  // 本を消費
        }
    }


}
