package fuzs.mutantmonsters.common.data.client;

import fuzs.mutantmonsters.common.MutantMonsters;
import fuzs.mutantmonsters.common.client.renderer.special.EndersoulHandSpecialRenderer;
import fuzs.mutantmonsters.common.init.ModBlocks;
import fuzs.mutantmonsters.common.init.ModItems;
import fuzs.mutantmonsters.common.init.ModSkullBlockTypes;
import fuzs.puzzleslib.common.api.client.data.v3.models.AbstractModelProvider;
import fuzs.puzzleslib.common.api.client.data.v3.models.ItemModelGenerationHelper;
import fuzs.puzzleslib.common.api.client.data.v3.models.ModelLocationHelper;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class ModModelProvider extends AbstractModelProvider {
    public static final Identifier TEMPLATE_SPAWN_EGG = ModelLocationHelper.getItemModel(MutantMonsters.id(
            "template_spawn_egg"));

    public ModModelProvider(DataProviderContext context) {
        super(context);
    }

    @Override
    public void addBlockModels(BlockModelGenerators blockModelGenerators) {
        ItemModelGenerationHelper.generateHead(ModBlocks.MUTANT_SKELETON_SKULL.value(),
                ModBlocks.MUTANT_SKELETON_WALL_SKULL.value(),
                ModSkullBlockTypes.MUTANT_SKELETON_SKULL,
                blockModelGenerators);
    }

    @Override
    public void addItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateLayeredItem(TEMPLATE_SPAWN_EGG,
                ModelLocationHelper.getItemTexture(MutantMonsters.id("spawn_egg")),
                ModelLocationHelper.getItemTexture(MutantMonsters.id("spawn_egg_overlay")));
        itemModelGenerators.generateFlatItem(ModItems.CREEPER_MINION_SPAWN_EGG.value(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CREEPER_MINION_TRACKER.value(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CREEPER_SHARD.value(),
                ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateHulkHammer(itemModelGenerators);
        this.generateEndersoulHand(itemModelGenerators);
        generateSpawnEgg(ModItems.MUTANT_CREEPER_SPAWN_EGG.value(), 5349438, 11013646, itemModelGenerators);
        generateSpawnEgg(ModItems.MUTANT_ENDERMAN_SPAWN_EGG.value(), 1447446, 8860812, itemModelGenerators);
        generateSpawnEgg(ModItems.MUTANT_SKELETON_SPAWN_EGG.value(), 12698049, 6310217, itemModelGenerators);
        generateSpawnEgg(ModItems.MUTANT_ZOMBIE_SPAWN_EGG.value(), 7969893, 44975, itemModelGenerators);
        generateSpawnEgg(ModItems.MUTANT_SNOW_GOLEM_SPAWN_EGG.value(), 15073279, 16753434, itemModelGenerators);
        generateSpawnEgg(ModItems.SPIDER_PIG_SPAWN_EGG.value(), 3419431, 15771042, itemModelGenerators);
        itemModelGenerators.generateFlatItem(ModItems.MUTANT_SKELETON_ARMS.value(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MUTANT_SKELETON_BOOTS.value(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MUTANT_SKELETON_CHESTPLATE.value(),
                ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MUTANT_SKELETON_LEGGINGS.value(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MUTANT_SKELETON_LIMB.value(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MUTANT_SKELETON_PELVIS.value(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MUTANT_SKELETON_RIB.value(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MUTANT_SKELETON_RIB_CAGE.value(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MUTANT_SKELETON_SHOULDER_PAD.value(),
                ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHEMICAL_X.value(), ModelTemplates.FLAT_ITEM);
    }

    public final void generateHulkHammer(ItemModelGenerators itemModelGenerators) {
        ItemModel.Unbaked itemModel = ItemModelUtils.plainModel(itemModelGenerators.createFlatItemModel(ModItems.HULK_HAMMER.value(),
                ModelTemplates.FLAT_HANDHELD_ITEM));
        ItemModel.Unbaked holdingModel = ItemModelUtils.plainModel(ModelLocationHelper.getItemModel(ModItems.HULK_HAMMER.value(),
                "_in_hand"));
        itemModelGenerators.itemModelOutput.accept(ModItems.HULK_HAMMER.value(),
                ItemModelGenerators.createFlatModelDispatch(itemModel, holdingModel));
    }

    public final void generateEndersoulHand(ItemModelGenerators itemModelGenerators) {
        ItemModel.Unbaked itemModel = ItemModelUtils.plainModel(itemModelGenerators.createFlatItemModel(ModItems.ENDERSOUL_HAND.value(),
                ModelTemplates.FLAT_ITEM));
        ItemModel.Unbaked holdingModel = ItemModelUtils.specialModel(ModelLocationHelper.getItemModel(ModItems.ENDERSOUL_HAND.value(),
                "_in_hand"), new EndersoulHandSpecialRenderer.Unbaked());
        itemModelGenerators.itemModelOutput.accept(ModItems.ENDERSOUL_HAND.value(),
                ItemModelGenerators.createFlatModelDispatch(itemModel, holdingModel));
    }

    public static void generateSpawnEgg(Item item, int backgroundColor, int highlightColor, ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.itemModelOutput.accept(item,
                ItemModelUtils.tintedModel(TEMPLATE_SPAWN_EGG,
                        ItemModelUtils.constantTint(backgroundColor),
                        ItemModelUtils.constantTint(highlightColor)));
    }
}
