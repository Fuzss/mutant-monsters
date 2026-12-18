package fuzs.mutantmonsters.common.handler;

import fuzs.mutantmonsters.common.MutantMonsters;
import fuzs.mutantmonsters.common.config.CommonConfig;
import fuzs.mutantmonsters.common.init.ModEntityTypes;
import fuzs.mutantmonsters.common.init.ModTags;
import fuzs.puzzleslib.common.api.biome.v2.BiomeLoadingPhase;
import fuzs.puzzleslib.common.api.biome.v2.BiomeTransformer;
import fuzs.puzzleslib.common.api.biome.v2.SpawnerDataBuilder;
import fuzs.puzzleslib.common.api.core.v1.context.BiomeTransformationsContext;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.biome.Biome;
import org.apache.commons.lang3.math.Fraction;

import java.util.function.Supplier;

public final class BiomeModificationsHandler {

    private BiomeModificationsHandler() {
        // NO-OP
    }

    public static void onRegisterBiomeTransformations(BiomeTransformationsContext context) {
        registerMutantSpawn(context,
                ModTags.Biomes.WITHOUT_MUTANT_CREEPER_SPAWNS,
                () -> MutantMonsters.CONFIG.get(CommonConfig.class).mutantCreeperSpawnWeight,
                EntityTypes.CREEPER.builtInRegistryHolder(),
                ModEntityTypes.MUTANT_CREEPER);
        registerMutantSpawn(context,
                ModTags.Biomes.WITHOUT_MUTANT_ENDERMAN_SPAWNS,
                () -> MutantMonsters.CONFIG.get(CommonConfig.class).mutantEndermanSpawnWeight,
                EntityTypes.ENDERMAN.builtInRegistryHolder(),
                ModEntityTypes.MUTANT_ENDERMAN);
        registerMutantSpawn(context,
                ModTags.Biomes.WITHOUT_MUTANT_SKELETON_SPAWNS,
                () -> MutantMonsters.CONFIG.get(CommonConfig.class).mutantSkeletonSpawnWeight,
                EntityTypes.SKELETON.builtInRegistryHolder(),
                ModEntityTypes.MUTANT_SKELETON);
        registerMutantSpawn(context,
                ModTags.Biomes.WITHOUT_MUTANT_ZOMBIE_SPAWNS,
                () -> MutantMonsters.CONFIG.get(CommonConfig.class).mutantZombieSpawnWeight,
                EntityTypes.ZOMBIE.builtInRegistryHolder(),
                ModEntityTypes.MUTANT_ZOMBIE);
    }

    private static void registerMutantSpawn(BiomeTransformationsContext context, TagKey<Biome> withoutSpawnsTag, Supplier<Double> spawnWeightSupplier, Holder.Reference<? extends EntityType<?>> vanillaEntityType, Holder.Reference<? extends EntityType<?>> mutantEntityType) {
        context.registerBiomeTransformation(BiomeLoadingPhase.ADD,
                (RegistryAccess registryAccess, Holder<Biome> biome) -> {
                    return !biome.is(withoutSpawnsTag);
                },
                (RegistryAccess registryAccess, Holder<Biome> biome, BiomeTransformer.Context transformation) -> {
                    Fraction spawnWeight = getSpawnWeight(spawnWeightSupplier);
                    SpawnerDataBuilder.create(transformation.mobSpawns(), vanillaEntityType.value())
                            .setWeight(spawnWeight)
                            .setMinCount(1)
                            .setMaxCount(1)
                            .apply(mutantEntityType.value());
                });
    }

    private static Fraction getSpawnWeight(Supplier<Double> spawnWeightSupplier) {
        float spawnWeight = spawnWeightSupplier.get().floatValue();
        if (spawnWeight == 0.0F) {
            return Fraction.ZERO;
        } else {
            return Fraction.getFraction(spawnWeight);
        }
    }
}
