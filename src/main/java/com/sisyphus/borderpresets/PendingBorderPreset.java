/*
 * Decompiled with CFR 0.152.
 */
package com.sisyphus.borderpresets;

import com.sisyphus.borderpresets.BorderPreset;
import java.util.concurrent.atomic.AtomicReference;

public final class PendingBorderPreset {
    private static final AtomicReference<BorderPreset> PENDING = new AtomicReference<BorderPreset>(BorderPreset.LARGE);

    private PendingBorderPreset() {
    }

    public static BorderPreset get() {
        return PENDING.get();
    }

    public static void set(BorderPreset preset) {
        PENDING.set(preset == null ? BorderPreset.LARGE : preset);
    }

    public static void reset() {
        PENDING.set(BorderPreset.LARGE);
    }
}

