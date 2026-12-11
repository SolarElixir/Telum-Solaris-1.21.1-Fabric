package net.solarelixir.solaris.world.gen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.BiomeKeys;
import net.solarelixir.solaris.entity.SolarisEntities;

public class SolarisEntitySpawns {
    public static void addSpawns() {
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(BiomeKeys.FOREST, BiomeKeys.FLOWER_FOREST),
                SpawnGroup.CREATURE, SolarisEntities.TREELING, 20, 1, 3);

        SpawnRestriction.register(SolarisEntities.TREELING, SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, AnimalEntity::isValidNaturalSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(BiomeKeys.FOREST, BiomeKeys.DARK_FOREST),
                SpawnGroup.CREATURE, SolarisEntities.MONSTROSITREE, 4, 1, 1);
        SpawnRestriction.register(SolarisEntities.MONSTROSITREE, SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnIgnoreLightLevel);

        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(
                BiomeKeys.FOREST,
                BiomeKeys.FLOWER_FOREST),
                SpawnGroup.CREATURE, SolarisEntities.MUSHLING, 20, 1, 1);

        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(
                BiomeKeys.DARK_FOREST),
                SpawnGroup.CREATURE, SolarisEntities.MUSHLING, 25, 1, 2);

        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(
                BiomeKeys.MUSHROOM_FIELDS),
                SpawnGroup.CREATURE, SolarisEntities.MUSHLING, 30, 3, 4);

        SpawnRestriction.register(SolarisEntities.MUSHLING, SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, AnimalEntity::isValidNaturalSpawn);
    }
}
