package fuzs.mutantmonsters.common.data.client;

import fuzs.mutantmonsters.common.init.ModParticleTypes;
import fuzs.puzzleslib.common.api.client.data.v3.particles.AbstractParticleProvider;
import net.minecraft.resources.Identifier;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;

public class ModParticleProvider extends AbstractParticleProvider {

    public ModParticleProvider(DataProviderContext context) {
        super(context);
    }

    @Override
    public void addParticles() {
        this.add(ModParticleTypes.ENDERSOUL.value(),
                Identifier.withDefaultNamespace("generic"),
                7);
        this.add(ModParticleTypes.SKULL_SPIRIT.value());
    }
}
