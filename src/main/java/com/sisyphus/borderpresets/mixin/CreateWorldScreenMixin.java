/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.worldselection.CreateWorldScreen
 *  net.minecraft.client.gui.screens.worldselection.WorldCreationContext
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.level.levelgen.presets.WorldPreset
 *  net.minecraft.world.level.storage.LevelStorageSource$LevelStorageAccess
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.sisyphus.borderpresets.mixin;

import com.sisyphus.borderpresets.BorderPresetScreen;
import com.sisyphus.borderpresets.PendingBorderPreset;
import com.sisyphus.borderpresets.WorldBorderPresetData;
import java.io.IOException;
import java.util.Optional;
import java.util.OptionalLong;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldCreationContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.storage.LevelStorageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={CreateWorldScreen.class})
public abstract class CreateWorldScreenMixin {
    @Unique
    private boolean borderPresets$modalShown;

    @Inject(method={"<init>"}, at={@At(value="HEAD")})
    private static void borderPresets$resetPendingPreset(Minecraft minecraft, Screen screen, WorldCreationContext context, Optional<ResourceKey<WorldPreset>> preset, OptionalLong seed, CallbackInfo callbackInfo) {
        PendingBorderPreset.reset();
    }

    @Inject(method={"init"}, at={@At(value="TAIL")})
    private void borderPresets$showPresetModal(CallbackInfo callbackInfo) {
        if (this.borderPresets$modalShown) {
            return;
        }
        this.borderPresets$modalShown = true;
        Minecraft minecraft = Minecraft.getInstance();
        CreateWorldScreen screen = (CreateWorldScreen) (Object) this;
        minecraft.execute(() -> {
            if (minecraft.screen == screen) {
                minecraft.setScreen((Screen) new BorderPresetScreen(screen));
            }
        });
    }

    @Inject(method={"createNewWorldDirectory"}, at={@At(value="RETURN")})
    private void borderPresets$writePreset(CallbackInfoReturnable<Optional<LevelStorageSource.LevelStorageAccess>> callbackInfo) {
        Optional access = (Optional)callbackInfo.getReturnValue();
        if (access.isEmpty()) {
            return;
        }
        try {
            WorldBorderPresetData.writeToNewWorld((LevelStorageSource.LevelStorageAccess)access.get(), PendingBorderPreset.get());
        }
        catch (IOException exception) {
            throw new IllegalStateException("Failed to save world border preset for new world", exception);
        }
    }
}

