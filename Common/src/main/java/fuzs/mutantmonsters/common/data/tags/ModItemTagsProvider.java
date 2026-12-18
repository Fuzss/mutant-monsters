package fuzs.mutantmonsters.common.data.tags;

import fuzs.mutantmonsters.common.init.ModItems;
import fuzs.mutantmonsters.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

public class ModItemTagsProvider extends AbstractTagsProvider<Item> {

    public ModItemTagsProvider(DataProviderContext context) {
        super(Registries.ITEM, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(ItemTags.BREWING_POTION_INPUTS).add(ModItems.CHEMICAL_X);
        this.tag(ItemTags.HEAD_ARMOR).add(ModItems.MUTANT_SKELETON_SKULL);
        this.tag(ItemTags.CHEST_ARMOR).add(ModItems.MUTANT_SKELETON_CHESTPLATE);
        this.tag(ItemTags.LEG_ARMOR).add(ModItems.MUTANT_SKELETON_LEGGINGS);
        this.tag(ItemTags.FOOT_ARMOR).add(ModItems.MUTANT_SKELETON_BOOTS);
        this.tag(ItemTags.DURABILITY_ENCHANTABLE)
                .add(ModItems.CREEPER_SHARD,
                        ModItems.HULK_HAMMER,
                        ModItems.ENDERSOUL_HAND,
                        ModItems.MUTANT_SKELETON_SKULL,
                        ModItems.ENDERSOUL_HAND);
        this.tag(ItemTags.SKULLS).add(ModItems.MUTANT_SKELETON_SKULL);
        this.tag(ItemTags.SHARP_WEAPON_ENCHANTABLE).add(ModItems.HULK_HAMMER);
        this.tag(ItemTags.FIRE_ASPECT_ENCHANTABLE).add(ModItems.HULK_HAMMER);
        this.tag(ItemTags.TRIMMABLE_ARMOR)
                .remove(ModItems.MUTANT_SKELETON_SKULL,
                        ModItems.MUTANT_SKELETON_CHESTPLATE,
                        ModItems.MUTANT_SKELETON_LEGGINGS,
                        ModItems.MUTANT_SKELETON_BOOTS);
        this.tag(ModTags.Items.REPAIRS_SKELETON_ARMOR).add(BlockItemIds.BONE_BLOCK.item());
        this.tag(ModTags.Items.SPIDER_PIG_FOOD)
                .add(BlockItemIds.CARROT_CROP.item(),
                        BlockItemIds.POTATO_CROP.item(),
                        ItemIds.BEETROOT,
                        ItemIds.PORKCHOP,
                        ItemIds.SPIDER_EYE);
    }
}
