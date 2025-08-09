package com.mumu17.mekanismenchantablemekasuit.registries;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import com.mumu17.mekanismenchantablemekasuit.MEM;
import mekanism.common.item.*;
import mekanism.common.registration.impl.ItemDeferredRegister;
import mekanism.common.registration.impl.ItemRegistryObject;
import mekanism.common.resource.IResource;
import mekanism.common.resource.PrimaryResource;
import mekanism.common.resource.ResourceType;
import mekanism.common.util.EnumUtils;
import net.minecraft.world.item.Item;

public class MEMItems {

    private MEMItems() {
    }

    public static final ItemDeferredRegister ITEMS = new ItemDeferredRegister(MEM.MODID);
    public static final Table<ResourceType, PrimaryResource, ItemRegistryObject<Item>> PROCESSED_RESOURCES = HashBasedTable.create();

    public static final ItemRegistryObject<ItemModule> MODULE_POWERED_ENCHANTMENT_UNIT = ITEMS.registerModule(MEMModules.POWERED_ENCHANTMENT_UNIT);

    static {
        for (ResourceType type : EnumUtils.RESOURCE_TYPES) {
            for (PrimaryResource resource : EnumUtils.PRIMARY_RESOURCES) {
                if (resource.has(type)) {
                    PROCESSED_RESOURCES.put(type, resource, registerResource(type, resource));
                }
            }
        }
    }

    private static ItemRegistryObject<Item> registerResource(ResourceType type, IResource resource) {
        return ITEMS.register(type.getRegistryPrefix() + "_" + resource.getRegistrySuffix());
    }
}
