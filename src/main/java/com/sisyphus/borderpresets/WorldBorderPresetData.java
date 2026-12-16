/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.HolderLookup$Provider
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtIo
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.nbt.Tag
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.level.saveddata.SavedData
 *  net.minecraft.world.level.saveddata.SavedData$Factory
 *  net.minecraft.world.level.storage.LevelResource
 *  net.minecraft.world.level.storage.LevelStorageSource$LevelStorageAccess
 */
package com.sisyphus.borderpresets;

import com.sisyphus.borderpresets.BorderPreset;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.level.storage.LevelStorageSource;

public final class WorldBorderPresetData
extends SavedData {
    public static final String ID = "border_presets";
    private static final String PRESET_KEY = "preset";
    private BorderPreset preset;

    public WorldBorderPresetData() {
        this(BorderPreset.LARGE);
    }

    public WorldBorderPresetData(BorderPreset preset) {
        this.preset = preset == null ? BorderPreset.LARGE : preset;
    }

    public BorderPreset preset() {
        return this.preset;
    }

    public void setPreset(BorderPreset preset) {
        this.preset = preset == null ? BorderPreset.LARGE : preset;
        this.setDirty();
    }

    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        tag.putString(PRESET_KEY, this.preset.id());
        return tag;
    }

    public static WorldBorderPresetData load(CompoundTag tag, HolderLookup.Provider registries) {
        return new WorldBorderPresetData(BorderPreset.byId(tag.getString(PRESET_KEY)));
    }

    public static SavedData.Factory<WorldBorderPresetData> factory() {
        return new SavedData.Factory<>(WorldBorderPresetData::new, WorldBorderPresetData::load, null);
    }

    public static WorldBorderPresetData getOrCreate(ServerLevel level) {
        return (WorldBorderPresetData)level.getDataStorage().computeIfAbsent(WorldBorderPresetData.factory(), ID);
    }

    public static void writeToNewWorld(LevelStorageSource.LevelStorageAccess access, BorderPreset preset) throws IOException {
        Path dataDirectory = access.getLevelPath(LevelResource.ROOT).resolve("data");
        Files.createDirectories(dataDirectory, new FileAttribute[0]);
        CompoundTag root = new CompoundTag();
        CompoundTag data = new CompoundTag();
        data.putString(PRESET_KEY, preset.id());
        root.put("data", (Tag)data);
        NbtUtils.addCurrentDataVersion((CompoundTag)root);
        NbtIo.writeCompressed((CompoundTag)root, (Path)dataDirectory.resolve("border_presets.dat"));
    }
}

