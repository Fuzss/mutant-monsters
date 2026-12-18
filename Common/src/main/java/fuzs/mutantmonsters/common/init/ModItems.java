package fuzs.mutantmonsters.common.init;

import fuzs.mutantmonsters.common.MutantMonsters;
import fuzs.mutantmonsters.common.world.item.*;
import fuzs.puzzleslib.common.api.item.v2.ArmorMaterialBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.DamageResistant;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;

public class ModItems {
    public static final ArmorMaterial MUTANT_SKELETON = ArmorMaterialBuilder.of(MutantMonsters.id(
                    "mutant_skeleton"), ModTags.Items.REPAIRS_SKELETON_ARMOR)
            .setDurability(15)
            .setDefense(2, 5, 6, 2)
            .setEnchantmentValue(9)
            .build();
    public static final ArmorMaterial MUTANT_SKELETON_HELMET = ArmorMaterialBuilder.copyOf(
            MUTANT_SKELETON).setNoAssetId().build();

    public static final Holder.Reference<Item> CREEPER_MINION_SPAWN_EGG = ModRegistry.REGISTRIES.registerSpawnEggItem(
            ModEntityTypes.CREEPER_MINION);
    public static final Holder.Reference<Item> MUTANT_CREEPER_SPAWN_EGG = ModRegistry.REGISTRIES.registerSpawnEggItem(
            ModEntityTypes.MUTANT_CREEPER);
    public static final Holder.Reference<Item> MUTANT_ENDERMAN_SPAWN_EGG = ModRegistry.REGISTRIES.registerSpawnEggItem(
            ModEntityTypes.MUTANT_ENDERMAN);
    public static final Holder.Reference<Item> MUTANT_SKELETON_SPAWN_EGG = ModRegistry.REGISTRIES.registerSpawnEggItem(
            ModEntityTypes.MUTANT_SKELETON);
    public static final Holder.Reference<Item> MUTANT_SNOW_GOLEM_SPAWN_EGG = ModRegistry.REGISTRIES.registerSpawnEggItem(
            ModEntityTypes.MUTANT_SNOW_GOLEM);
    public static final Holder.Reference<Item> MUTANT_ZOMBIE_SPAWN_EGG = ModRegistry.REGISTRIES.registerSpawnEggItem(
            ModEntityTypes.MUTANT_ZOMBIE);
    public static final Holder.Reference<Item> SPIDER_PIG_SPAWN_EGG = ModRegistry.REGISTRIES.registerSpawnEggItem(
            ModEntityTypes.SPIDER_PIG);
    public static final Holder.Reference<Item> CREEPER_MINION_TRACKER = ModRegistry.REGISTRIES.registerItem(
            "creeper_minion_tracker",
            () -> new Item.Properties().stacksTo(1));
    public static final Holder.Reference<Item> CREEPER_SHARD = ModRegistry.REGISTRIES.registerItem("creeper_shard",
            CreeperShardItem::new,
            () -> new Item.Properties().durability(16)
                    .rarity(Rarity.UNCOMMON)
                    .attributes(CreeperShardItem.createAttributes())
                    .component(DataComponents.TOOL, CreeperShardItem.createToolProperties())
                    .delayedComponent(DataComponents.DAMAGE_RESISTANT, (HolderLookup.Provider context) -> {
                        return new DamageResistant(context.getOrThrow(DamageTypeTags.IS_EXPLOSION));
                    }));
    public static final Holder.Reference<Item> ENDERSOUL_HAND = ModRegistry.REGISTRIES.registerItem(
            "endersoul_hand",
            EndersoulHandItem::new,
            () -> new Item.Properties().durability(240)
                    .rarity(Rarity.EPIC)
                    .enchantable(20)
                    .attributes(EndersoulHandItem.createAttributes())
                    .component(DataComponents.TOOL, EndersoulHandItem.createToolProperties())
                    .component(DataComponents.WEAPON, new Weapon(1))
                    .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
    public static final Holder.Reference<Item> HULK_HAMMER = ModRegistry.REGISTRIES.registerItem("hulk_hammer",
            HulkHammerItem::new,
            () -> new Item.Properties().durability(150)
                    .rarity(Rarity.UNCOMMON)
                    .attributes(HulkHammerItem.createAttributes())
                    .component(DataComponents.TOOL, HulkHammerItem.createToolProperties())
                    .enchantable(15)
                    .component(DataComponents.WEAPON, new Weapon(1, 10.0F)));
    public static final Holder.Reference<Item> MUTANT_SKELETON_ARMS = ModRegistry.REGISTRIES.registerItem(
            "mutant_skeleton_arms");
    public static final Holder.Reference<Item> MUTANT_SKELETON_LIMB = ModRegistry.REGISTRIES.registerItem(
            "mutant_skeleton_limb");
    public static final Holder.Reference<Item> MUTANT_SKELETON_PELVIS = ModRegistry.REGISTRIES.registerItem(
            "mutant_skeleton_pelvis");
    public static final Holder.Reference<Item> MUTANT_SKELETON_RIB = ModRegistry.REGISTRIES.registerItem(
            "mutant_skeleton_rib");
    public static final Holder.Reference<Item> MUTANT_SKELETON_RIB_CAGE = ModRegistry.REGISTRIES.registerItem(
            "mutant_skeleton_rib_cage");
    public static final Holder.Reference<Item> MUTANT_SKELETON_SHOULDER_PAD = ModRegistry.REGISTRIES.registerItem(
            "mutant_skeleton_shoulder_pad");
    public static final Holder.Reference<Item> MUTANT_SKELETON_SKULL = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.MUTANT_SKELETON_SKULL,
            (Block block, Item.Properties properties) -> new ArmorBlockItem(block,
                    ModBlocks.MUTANT_SKELETON_WALL_SKULL.value(),
                    MUTANT_SKELETON_HELMET,
                    properties),
            () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final Holder.Reference<Item> MUTANT_SKELETON_CHESTPLATE = ModRegistry.REGISTRIES.registerItem(
            "mutant_skeleton_chestplate",
            (Item.Properties properties) -> new SkeletonArmorItem(MUTANT_SKELETON,
                    ArmorType.CHESTPLATE,
                    properties));
    public static final Holder.Reference<Item> MUTANT_SKELETON_LEGGINGS = ModRegistry.REGISTRIES.registerItem(
            "mutant_skeleton_leggings",
            (Item.Properties properties) -> new SkeletonArmorItem(MUTANT_SKELETON,
                    ArmorType.LEGGINGS,
                    properties));
    public static final Holder.Reference<Item> MUTANT_SKELETON_BOOTS = ModRegistry.REGISTRIES.registerItem(
            "mutant_skeleton_boots",
            (Item.Properties properties) -> new SkeletonArmorItem(MUTANT_SKELETON,
                    ArmorType.BOOTS,
                    properties));
    public static final Holder.Reference<Item> CHEMICAL_X = ModRegistry.REGISTRIES.registerItem("chemical_x",
            ChemicalXItem::new,
            () -> new Item.Properties().stacksTo(16)
                    .useCooldown(0.5F)
                    .component(DataComponents.POTION_CONTENTS, ChemicalXItem.getPotionContents())
                    .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
                    .component(DataComponents.TOOLTIP_DISPLAY,
                            TooltipDisplay.DEFAULT.withHidden(DataComponents.POTION_CONTENTS, true)));

    public static void bootstrap() {
        // NO-OP
    }
}
