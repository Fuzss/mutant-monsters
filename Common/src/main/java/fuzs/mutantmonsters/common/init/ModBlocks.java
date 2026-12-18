package fuzs.mutantmonsters.common.init;

import fuzs.mutantmonsters.common.world.level.block.SkullWithItemComponentsBlock;
import fuzs.mutantmonsters.common.world.level.block.WallSkullWithItemComponentsBlock;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.PushReaction;

public class ModBlocks {
    public static final Holder.Reference<Block> MUTANT_SKELETON_SKULL = ModRegistry.REGISTRIES.registerBlock(
            "mutant_skeleton_skull",
            (BlockBehaviour.Properties properties) -> new SkullWithItemComponentsBlock(
                    ModSkullBlockTypes.MUTANT_SKELETON_SKULL, properties),
            () -> BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.SKELETON)
                    .strength(1.0F)
                    .pushReaction(PushReaction.POPPED));
    public static final Holder.Reference<Block> MUTANT_SKELETON_WALL_SKULL = ModRegistry.REGISTRIES.registerBlock(
            "mutant_skeleton_wall_skull",
            (BlockBehaviour.Properties properties) -> new WallSkullWithItemComponentsBlock(
                    ModSkullBlockTypes.MUTANT_SKELETON_SKULL, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(MUTANT_SKELETON_SKULL.value())
                    .overrideLootTable(MUTANT_SKELETON_SKULL.value().getLootTable())
                    .overrideDescription(MUTANT_SKELETON_SKULL.value().getDescriptionId()));

    public static void bootstrap() {
        // NO-OP
    }
}
