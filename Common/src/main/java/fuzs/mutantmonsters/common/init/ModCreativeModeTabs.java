package fuzs.mutantmonsters.common.init;

import net.minecraft.core.Holder;
import net.minecraft.world.item.CreativeModeTab;

public class ModCreativeModeTabs {
    public static final Holder.Reference<CreativeModeTab> CREATIVE_MODE_TAB = ModRegistry.REGISTRIES.registerCreativeModeTab(
            ModItems.ENDERSOUL_HAND);

    public static void bootstrap() {
        // NO-OP
    }
}
