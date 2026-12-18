package fuzs.mutantmonsters.common.init;

import fuzs.mutantmonsters.common.world.level.block.entity.SkullWithItemComponentsBlockEntity;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Set;

public class ModBlockEntityTypes {
    public static final Holder.Reference<BlockEntityType<SkullWithItemComponentsBlockEntity>> SKULL = ModRegistry.REGISTRIES.registerBlockEntityType(
            "skull",
            SkullWithItemComponentsBlockEntity::new,
            () -> Set.of(ModBlocks.MUTANT_SKELETON_SKULL.value(), ModBlocks.MUTANT_SKELETON_WALL_SKULL.value()));

    public static void bootstrap() {
        // NO-OP
    }
}
