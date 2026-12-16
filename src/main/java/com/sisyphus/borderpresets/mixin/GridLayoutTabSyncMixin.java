/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.tabs.GridLayoutTab
 *  net.minecraft.client.gui.navigation.ScreenRectangle
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.sisyphus.borderpresets.mixin;

import com.sisyphus.borderpresets.BorderPresetButtonRegistry;
import com.sisyphus.borderpresets.PendingBorderPreset;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={GridLayoutTab.class})
public abstract class GridLayoutTabSyncMixin {
    @Inject(method={"doLayout"}, at={@At(value="TAIL")})
    private void borderPresets$syncButton(ScreenRectangle rectangle, CallbackInfo callbackInfo) {
        Button button = BorderPresetButtonRegistry.get((GridLayoutTab) (Object) this);
        if (button != null) {
            button.setMessage(PendingBorderPreset.get().buttonLabel());
        }
    }
}

