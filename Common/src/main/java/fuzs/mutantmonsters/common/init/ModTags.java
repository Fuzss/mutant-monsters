package fuzs.mutantmonsters.common.init;

import fuzs.mutantmonsters.common.MutantMonsters;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Biomes {
        public static final TagKey<Biome> WITHOUT_MUTANT_ZOMBIE_SPAWNS = register("without_mutant_zombie_spawns");
        public static final TagKey<Biome> WITHOUT_MUTANT_SKELETON_SPAWNS = register("without_mutant_skeleton_spawns");
        public static final TagKey<Biome> WITHOUT_MUTANT_ENDERMAN_SPAWNS = register("without_mutant_enderman_spawns");
        public static final TagKey<Biome> WITHOUT_MUTANT_CREEPER_SPAWNS = register("without_mutant_creeper_spawns");

        private static TagKey<Biome> register(String name) {
            return TagKey.create(Registries.BIOME, MutantMonsters.id(name));
        }
    }

    public static class EntityTypes {
        public static final TagKey<EntityType<?>> SPIDER_PIG_TARGETS = register("spider_pig_targets");
        public static final TagKey<EntityType<?>> SPIDER_PIG_FRIENDS = register("spider_pig_friends");
        public static final TagKey<EntityType<?>> ENDER_FRIENDS = register("ender_friends");
        public static final TagKey<EntityType<?>> MUTANTS = register("mutants");
        public static final TagKey<EntityType<?>> BOSSES = registerCommon("bosses");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, MutantMonsters.id(name));
        }

        private static TagKey<EntityType<?>> registerCommon(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("c", name));
        }
    }

    public static class Items {
        public static final TagKey<Item> SPIDER_PIG_FOOD = register("spider_pig_food");
        public static final TagKey<Item> REPAIRS_SKELETON_ARMOR = register("repairs_skeleton_armor");

        private static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, MutantMonsters.id(name));
        }
    }

    public static class Blocks {
        public static final TagKey<Block> ENDERSOUL_HAND_HOLDABLE_IMMUNE = register("endersoul_hand_holdable_immune");
        public static final TagKey<Block> MUTANT_ENDERMAN_HOLDABLE_IMMUNE = register(
                "mutant_enderman_holdable_immune");
        public static final TagKey<Block> TURNS_INTO_DIRT = register("turns_into_dirt");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, MutantMonsters.id(name));
        }
    }

    public static class DamageTypes {
        public static final TagKey<DamageType> MUTANT_ENDERMAN_DODGE = register("mutant_enderman_dodge");

        private static TagKey<DamageType> register(String name) {
            return TagKey.create(Registries.DAMAGE_TYPE, MutantMonsters.id(name));
        }
    }
}
