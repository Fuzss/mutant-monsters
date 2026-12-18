package fuzs.mutantmonsters.common.init;

import net.minecraft.core.Holder;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;

public class ModParticleTypes {
    public static final Holder.Reference<SimpleParticleType> ENDERSOUL = ModRegistry.REGISTRIES.register(
            Registries.PARTICLE_TYPE,
            "endersoul",
            () -> new SimpleParticleType(false));
    public static final Holder.Reference<SimpleParticleType> SKULL_SPIRIT = ModRegistry.REGISTRIES.register(
            Registries.PARTICLE_TYPE,
            "skull_spirit",
            () -> new SimpleParticleType(true));

    public static void bootstrap() {
        // NO-OP
    }
}
