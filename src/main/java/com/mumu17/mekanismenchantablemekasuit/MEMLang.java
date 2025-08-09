package com.mumu17.mekanismenchantablemekasuit;

import mekanism.api.text.ILangEntry;
import net.minecraft.Util;
import org.jetbrains.annotations.NotNull;

public enum MEMLang implements ILangEntry {

    MODULE_ENCHANTMENT_UNIT("module", "enchantment_unit");

    private final String key;

    MEMLang(String type, String path) {
        this(Util.makeDescriptionId(type, MEM.rl(path)));
    }

    MEMLang(String key) {
        this.key = key;
    }

    @Override
    public @NotNull String getTranslationKey() {
        return key;
    }
}
