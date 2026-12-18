package fuzs.mutantmonsters.common.data.loot;

import fuzs.mutantmonsters.common.init.ModItems;
import fuzs.mutantmonsters.common.init.ModLootTables;
import fuzs.puzzleslib.common.api.data.v3.loot.AbstractLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class ModBodyPartLootProvider extends AbstractLootSubProvider {

    public ModBodyPartLootProvider(LootTableSubProvider.Context output) {
        super(output);
    }

    @Override
    public void generate() {
        this.output.accept(ModLootTables.MUTANT_SKELETON_PELVIS,
                getBodyPartBuilder(ModItems.MUTANT_SKELETON_PELVIS.value())
        );
        this.output.accept(ModLootTables.MUTANT_SKELETON_RIB,
                getBodyPartBuilder(ModItems.MUTANT_SKELETON_RIB.value())
        );
        this.output.accept(ModLootTables.MUTANT_SKELETON_SKULL,
                getBodyPartBuilder(ModItems.MUTANT_SKELETON_SKULL.value())
        );
        this.output.accept(ModLootTables.MUTANT_SKELETON_LIMB,
                getBodyPartBuilder(ModItems.MUTANT_SKELETON_LIMB.value())
        );
        this.output.accept(ModLootTables.MUTANT_SKELETON_SHOULDER_PAD,
                getBodyPartBuilder(ModItems.MUTANT_SKELETON_SHOULDER_PAD.value())
        );
    }

    private static LootTable.Builder getBodyPartBuilder(Item item) {
        return LootTable.lootTable().withPool(LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(LootItem.lootTableItem(item).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))));
    }
}
