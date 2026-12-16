/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.tabs.GridLayoutTab
 */
package com.sisyphus.borderpresets;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;

public final class BorderPresetButtonRegistry {
    private static final Map<GridLayoutTab, Button> BUTTONS = new WeakHashMap<GridLayoutTab, Button>();

    private BorderPresetButtonRegistry() {
    }

    public static void set(GridLayoutTab tab, Button button) {
        BUTTONS.put(tab, button);
    }

    public static Button get(GridLayoutTab tab) {
        return BUTTONS.get(tab);
    }
}

