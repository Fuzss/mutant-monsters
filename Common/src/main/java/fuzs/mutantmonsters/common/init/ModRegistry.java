package fuzs.mutantmonsters.common.init;

import fuzs.mutantmonsters.common.MutantMonsters;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(MutantMonsters.MOD_ID);

    public static void bootstrap() {
        ModBlocks.bootstrap();
        ModBlockEntityTypes.bootstrap();
        ModSkullBlockTypes.bootstrap();
        ModMobEffects.bootstrap();
        ModEntityTypes.bootstrap();
        ModItems.bootstrap();
        ModCreativeModeTabs.bootstrap();
        ModParticleTypes.bootstrap();
        ModEntityDataSerializers.bootstrap();
        ModContextKeySets.bootstrap();
        ModAttachmentTypes.bootstrap();
        ModSoundEvents.bootstrap();
    }
}
