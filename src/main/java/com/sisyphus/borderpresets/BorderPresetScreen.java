/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.worldselection.CreateWorldScreen
 *  net.minecraft.network.chat.Component
 */
package com.sisyphus.borderpresets;

import com.sisyphus.borderpresets.BorderPreset;
import com.sisyphus.borderpresets.PendingBorderPreset;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.network.chat.Component;

public class BorderPresetScreen
extends Screen {
    private static final int BUTTON_WIDTH = 220;
    private static final int BUTTON_HEIGHT = 20;
    private static final int BUTTON_GAP = 4;
    private final CreateWorldScreen parent;
    private final Map<BorderPreset, Button> presetButtons = new EnumMap<BorderPreset, Button>(BorderPreset.class);
    private BorderPreset selected;

    public BorderPresetScreen(CreateWorldScreen parent) {
        super((Component)Component.translatable((String)"border_presets.modal.title"));
        this.parent = parent;
        this.selected = PendingBorderPreset.get();
    }

    protected void init() {
        this.presetButtons.clear();
        int buttonWidth = Math.min(220, this.width - 40);
        int x = this.width / 2 - buttonWidth / 2;
        int buttonY = this.height / 2 - 24;
        for (BorderPreset preset : BorderPreset.values()) {
            Button button = Button.builder((Component)BorderPresetScreen.optionLabel(preset), pressed -> this.select(preset)).bounds(x, buttonY, buttonWidth, 20).build();
            button.active = preset != this.selected;
            this.addRenderableWidget(button);
            this.presetButtons.put(preset, button);
            buttonY += 24;
        }
        this.addRenderableWidget(Button.builder((Component)Component.translatable((String)"border_presets.modal.continue"), pressed -> this.confirm()).bounds(x, this.height / 2 + 68, buttonWidth, 20).build());
    }

    private void select(BorderPreset preset) {
        this.selected = preset;
        this.presetButtons.forEach((candidate, button) -> {
            button.active = candidate != preset;
        });
    }

    private void confirm() {
        PendingBorderPreset.set(this.selected);
        this.minecraft.setScreen((Screen)this.parent);
    }

    public void onClose() {
        this.minecraft.setScreen((Screen)this.parent);
    }

    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int centerX = this.width / 2;
        graphics.drawCenteredString(this.font, this.title, centerX, this.height / 2 - 78, 0xFFFFFF);
        graphics.drawCenteredString(this.font, (Component)Component.translatable((String)"border_presets.modal.description"), centerX, this.height / 2 - 58, 0xA0A0A0);
        graphics.drawCenteredString(this.font, (Component)Component.translatable((String)"border_presets.modal.description.line2"), centerX, this.height / 2 - 45, 0xA0A0A0);
        graphics.drawCenteredString(this.font, (Component)Component.translatable((String)"border_presets.modal.selected", (Object[])new Object[]{this.selected.displayName()}), centerX, this.height / 2 + 52, 0xFFFF80);
    }

    private static Component optionLabel(BorderPreset preset) {
        return Component.translatable((String)"border_presets.modal.option", (Object[])new Object[]{preset.displayName(), preset.formatSize()});
    }
}

