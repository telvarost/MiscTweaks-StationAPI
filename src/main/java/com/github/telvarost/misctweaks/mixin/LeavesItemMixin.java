package com.github.telvarost.misctweaks.mixin;

import com.github.telvarost.misctweaks.Config;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.item.BlockItem;
import net.minecraft.item.LeavesBlockItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LeavesBlockItem.class)
public class LeavesItemMixin extends BlockItem {
    public LeavesItemMixin(int i) {
        super(i);
        this.setMaxDamage(0);
        this.setHasSubtypes(true);
    }


    @ModifyReturnValue(
            method = "getPlacementMetadata",
            at = @At("RETURN")
    )
    public int miscTweaks_getMetaData(int original) {
        if (Config.config.FLORA_CONFIG.enablePlayerPlacedLeafPersistence) {
            /* 0x4 makes the leaves persistent, removing 0x8 takes away the initial decay region */
            return ((original | 0x4) & ~0x8);
        } else {
            return original;
        }
    }
}
