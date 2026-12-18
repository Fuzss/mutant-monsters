package fuzs.mutantmonsters.common.data.recipes;

import fuzs.mutantmonsters.common.init.ModItems;
import fuzs.puzzleslib.common.api.data.v3.recipes.AbstractRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

public class ModRecipeProvider extends AbstractRecipeProvider {

    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    public void buildRecipes() {
        this.shaped(RecipeCategory.TOOLS, ModItems.CREEPER_MINION_TRACKER.value())
                .define('I', Items.IRON_INGOT)
                .define('S', ModItems.CREEPER_SHARD.value())
                .pattern(" I ")
                .pattern("ISI")
                .pattern(" I ")
                .unlockedBy(getHasName(ModItems.CREEPER_SHARD.value()),
                        this.has(ModItems.CREEPER_SHARD.value()))
                .save(this.output);
        this.shaped(RecipeCategory.COMBAT, ModItems.MUTANT_SKELETON_ARMS.value())
                .define('S', ModItems.MUTANT_SKELETON_SHOULDER_PAD.value())
                .define('L', ModItems.MUTANT_SKELETON_LIMB.value())
                .pattern("S S")
                .pattern("L L")
                .pattern("L L")
                .unlockedBy(getHasName(ModItems.MUTANT_SKELETON_SHOULDER_PAD.value()),
                        this.has(ModItems.MUTANT_SKELETON_SHOULDER_PAD.value()))
                .unlockedBy(getHasName(ModItems.MUTANT_SKELETON_LIMB.value()),
                        this.has(ModItems.MUTANT_SKELETON_LIMB.value()))
                .save(this.output);
        this.shaped(RecipeCategory.COMBAT, ModItems.MUTANT_SKELETON_BOOTS.value())
                .define('L', ModItems.MUTANT_SKELETON_LIMB.value())
                .pattern("L L")
                .unlockedBy(getHasName(ModItems.MUTANT_SKELETON_LIMB.value()),
                        this.has(ModItems.MUTANT_SKELETON_LIMB.value()))
                .save(this.output);
        this.shaped(RecipeCategory.COMBAT, ModItems.MUTANT_SKELETON_CHESTPLATE.value())
                .define('A', ModItems.MUTANT_SKELETON_ARMS.value())
                .define('R', ModItems.MUTANT_SKELETON_RIB_CAGE.value())
                .pattern("A")
                .pattern("R")
                .unlockedBy(getHasName(ModItems.MUTANT_SKELETON_ARMS.value()),
                        this.has(ModItems.MUTANT_SKELETON_ARMS.value()))
                .unlockedBy(getHasName(ModItems.MUTANT_SKELETON_RIB_CAGE.value()),
                        this.has(ModItems.MUTANT_SKELETON_RIB_CAGE.value()))
                .save(this.output);
        this.shaped(RecipeCategory.COMBAT, ModItems.MUTANT_SKELETON_LEGGINGS.value())
                .define('P', ModItems.MUTANT_SKELETON_PELVIS.value())
                .define('L', ModItems.MUTANT_SKELETON_LIMB.value())
                .pattern(" P ")
                .pattern("L L")
                .unlockedBy(getHasName(ModItems.MUTANT_SKELETON_PELVIS.value()),
                        this.has(ModItems.MUTANT_SKELETON_PELVIS.value()))
                .unlockedBy(getHasName(ModItems.MUTANT_SKELETON_LIMB.value()),
                        this.has(ModItems.MUTANT_SKELETON_LIMB.value()))
                .save(this.output);
        this.shaped(RecipeCategory.COMBAT, ModItems.MUTANT_SKELETON_RIB_CAGE.value())
                .define('R', ModItems.MUTANT_SKELETON_RIB.value())
                .pattern("R R")
                .pattern("R R")
                .pattern("R R")
                .unlockedBy(getHasName(ModItems.MUTANT_SKELETON_RIB.value()),
                        this.has(ModItems.MUTANT_SKELETON_RIB.value()))
                .save(this.output);
    }
}
