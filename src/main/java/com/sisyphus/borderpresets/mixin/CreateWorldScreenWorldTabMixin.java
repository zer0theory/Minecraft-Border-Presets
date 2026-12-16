/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Tooltip
 *  net.minecraft.client.gui.components.tabs.GridLayoutTab
 *  net.minecraft.client.gui.layouts.GridLayout
 *  net.minecraft.client.gui.layouts.LayoutElement
 *  net.minecraft.client.gui.screens.worldselection.CreateWorldScreen
 *  net.minecraft.network.chat.Component
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.sisyphus.borderpresets.mixin;

import com.sisyphus.borderpresets.BorderPresetButtonRegistry;
import com.sisyphus.borderpresets.PendingBorderPreset;
import com.sisyphus.borderpresets.mixin.GridLayoutTabAccessor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets={"net.minecraft.client.gui.screens.worldselection.CreateWorldScreen$WorldTab"})
public abstract class CreateWorldScreenWorldTabMixin
extends GridLayoutTab {
    protected CreateWorldScreenWorldTabMixin(Component title) {
        super(title);
    }

    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    private void borderPresets$addButton(CreateWorldScreen screen, CallbackInfo callbackInfo) {
        Button button = Button.builder((Component)PendingBorderPreset.get().buttonLabel(), pressed -> {
            PendingBorderPreset.set(PendingBorderPreset.get().next());
            pressed.setMessage(PendingBorderPreset.get().buttonLabel());
        }).width(310).build();
        button.setTooltip(Tooltip.create((Component)Component.translatable((String)"border_presets.tooltip")));
        GridLayout layout = ((GridLayoutTabAccessor)((Object)this)).borderPresets$getLayout();
        layout.addChild((LayoutElement)button, 4, 0, 1, 2, layout.newCellSettings().alignHorizontallyCenter());
        BorderPresetButtonRegistry.set(this, button);
    }
}

