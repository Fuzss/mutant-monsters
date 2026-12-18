package fuzs.mutantmonsters.common.init;

import fuzs.mutantmonsters.common.MutantMonsters;
import net.minecraft.world.level.block.SkullBlock;

public class ModSkullBlockTypes {
    public static final SkullBlock.Type MUTANT_SKELETON_SKULL = MutantMonsters.id("mutant_skeleton")::toString;

    public static void bootstrap() {
        // NO-OP
    }
}
