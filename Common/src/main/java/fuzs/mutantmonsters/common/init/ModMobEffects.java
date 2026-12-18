package fuzs.mutantmonsters.common.init;

import fuzs.mutantmonsters.common.world.effect.ChemicalXMobEffect;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class ModMobEffects {
    public static final Holder.Reference<MobEffect> CHEMICAL_X = ModRegistry.REGISTRIES.registerMobEffect("chemical_x",
            () -> new ChemicalXMobEffect(MobEffectCategory.HARMFUL, 0x000000));

    public static void bootstrap() {
        // NO-OP
    }
}
