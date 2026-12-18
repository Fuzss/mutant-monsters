package fuzs.mutantmonsters.common.init;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.context.ContextKeySet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

public class ModContextKeySets {
    public static final Holder.Reference<ContextKeySet> BODY_PART = ModRegistry.REGISTRIES.register(
            Registries.CONTEXT_KEY_SET,
            "body_part",
            () -> new ContextKeySet.Builder().required(LootContextParams.THIS_ENTITY).build());

    public static void bootstrap() {
        // NO-OP
    }
}
