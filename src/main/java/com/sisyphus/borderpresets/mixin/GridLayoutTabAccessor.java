/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.tabs.GridLayoutTab
 *  net.minecraft.client.gui.layouts.GridLayout
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.sisyphus.borderpresets.mixin;

import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.layouts.GridLayout;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={GridLayoutTab.class})
public interface GridLayoutTabAccessor {
    @Accessor(value="layout")
    public GridLayout borderPresets$getLayout();
}

