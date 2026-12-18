package fuzs.mutantmonsters.common.data.loot;

import fuzs.mutantmonsters.common.init.ModLootTables;
import fuzs.puzzleslib.common.api.data.v3.loot.AbstractLootSubProvider;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;

public class ModEntityLootProvider extends AbstractLootSubProvider {

    public ModEntityLootProvider(LootTableSubProvider.Context output) {
        super(output);
    }

    @Override
    public void generate() {
        this.output.accept(ModLootTables.MUTANT_ENDERMAN_CONTINUOUS,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(Items.ENDER_PEARL))
                                .add(LootItem.lootTableItem(Items.ENDER_EYE))));
        this.output.accept(ModLootTables.CHARGED_MUTANT_CREEPER,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .add(NestedLootTable.lootTableReference(this.output.lookup(Registries.LOOT_TABLE)
                                        .getOrThrow(BuiltInLootTables.CHARGED_CREEPER)))));
        this.output.accept(ModLootTables.CHARGED_CREEPER_MINION,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .add(NestedLootTable.lootTableReference(this.output.lookup(Registries.LOOT_TABLE)
                                        .getOrThrow(BuiltInLootTables.CHARGED_CREEPER)))));
    }
}
