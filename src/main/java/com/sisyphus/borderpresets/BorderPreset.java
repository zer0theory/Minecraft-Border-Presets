/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 */
package com.sisyphus.borderpresets;

import java.util.Locale;
import net.minecraft.network.chat.Component;

public enum BorderPreset {
    SMALL("small", 0.1),
    MEDIUM("medium", 0.3),
    LARGE("large", 1.0);

    public static final double DEFAULT_BORDER_SIZE = 5.9999968E7;
    private final String id;
    private final double fraction;

    private BorderPreset(String id, double fraction) {
        this.id = id;
        this.fraction = fraction;
    }

    public String id() {
        return this.id;
    }

    public double sizeBlocks() {
        return 5.9999968E7 * this.fraction;
    }

    public String formatSize() {
        return String.format(Locale.ROOT, "%,.0f", this.sizeBlocks());
    }

    public Component displayName() {
        return Component.translatable((String)("border_presets.preset." + this.id));
    }

    public Component buttonLabel() {
        return Component.translatable((String)"border_presets.button", (Object[])new Object[]{this.displayName(), this.formatSize()});
    }

    public BorderPreset next() {
        return switch (this) {
            case SMALL -> MEDIUM;
            case MEDIUM -> LARGE;
            case LARGE -> SMALL;
        };
    }

    public static BorderPreset byId(String id) {
        for (BorderPreset preset : BorderPreset.values()) {
            if (!preset.id.equals(id)) continue;
            return preset;
        }
        return LARGE;
    }
}

