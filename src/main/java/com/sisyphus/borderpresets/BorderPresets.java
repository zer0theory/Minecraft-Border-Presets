/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  net.minecraft.core.BlockPos
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.border.WorldBorder
 *  net.minecraft.world.level.storage.LevelResource
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.fml.common.Mod
 *  net.neoforged.neoforge.common.NeoForge
 *  net.neoforged.neoforge.event.server.ServerAboutToStartEvent
 *  net.neoforged.neoforge.event.server.ServerStartedEvent
 *  org.slf4j.Logger
 */
package com.sisyphus.borderpresets;

import com.mojang.logging.LogUtils;
import com.sisyphus.borderpresets.BorderPreset;
import com.sisyphus.borderpresets.WorldBorderPresetData;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.storage.LevelResource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import org.slf4j.Logger;

@Mod(value="border_presets")
public final class BorderPresets {
    public static final String MODID = "border_presets";
    private static final int DEFAULT_MAX_CHUNKS_PER_PLAYER = 32;
    private static final int DEFAULT_MAX_DISTANCE_IN_CHUNKS = 64;
    private static final Logger LOGGER = LogUtils.getLogger();

    public BorderPresets(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(BorderPresets::onServerAboutToStart);
        NeoForge.EVENT_BUS.addListener(BorderPresets::onServerStarted);
    }

    private static void onServerAboutToStart(ServerAboutToStartEvent event) {
        MinecraftServer server = event.getServer();
        Path alwaysLoadedFile = server.getWorldPath(LevelResource.ROOT).resolve("alwaysloaded.json");
        if (Files.exists(alwaysLoadedFile, new LinkOption[0])) {
            return;
        }
        try {
            Files.createDirectories(alwaysLoadedFile.getParent(), new FileAttribute[0]);
            Files.writeString(alwaysLoadedFile, (CharSequence)"{\n  \"maxChunksPerPlayer\": %d,\n  \"maxDistanceInChunks\": %d,\n  \"chunks\": []\n}\n".formatted(32, 64), new OpenOption[0]);
            LOGGER.info("Created {} with maxChunksPerPlayer={}", (Object)alwaysLoadedFile, (Object)32);
        }
        catch (IOException exception) {
            LOGGER.warn("Could not create {}; AlwaysLoaded will use its own default chunk limit", (Object)alwaysLoadedFile, (Object)exception);
        }
    }

    private static void onServerStarted(ServerStartedEvent event) {
        ServerLevel end;
        MinecraftServer server = event.getServer();
        ServerLevel overworld = server.overworld();
        WorldBorderPresetData data = WorldBorderPresetData.getOrCreate(overworld);
        BorderPreset preset = data.preset();
        BlockPos spawn = overworld.getSharedSpawnPos();
        WorldBorder border = overworld.getWorldBorder();
        double overworldSize = preset.sizeBlocks();
        border.setCenter((double)spawn.getX() + 0.5, (double)spawn.getZ() + 0.5);
        border.setSize(overworldSize);
        LOGGER.info("Applied world border preset '{}' ({} blocks across) centered at ({}, {})", new Object[]{preset.id(), preset.formatSize(), spawn.getX(), spawn.getZ()});
        ServerLevel nether = server.getLevel(Level.NETHER);
        if (nether != null) {
            WorldBorder netherBorder = nether.getWorldBorder();
            netherBorder.setSize(overworldSize / 8.0);
            LOGGER.info("Applied Nether world border preset '{}' ({} blocks across)", (Object)preset.id(), (Object)netherBorder.getSize());
        }
        if ((end = server.getLevel(Level.END)) != null) {
            WorldBorder endBorder = end.getWorldBorder();
            endBorder.setSize(overworldSize);
            LOGGER.info("Applied The End world border preset '{}' ({} blocks across)", (Object)preset.id(), (Object)endBorder.getSize());
        }
    }
}

