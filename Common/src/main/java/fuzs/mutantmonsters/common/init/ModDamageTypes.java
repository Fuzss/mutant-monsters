package fuzs.mutantmonsters.common.init;

import fuzs.mutantmonsters.common.MutantMonsters;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

public class ModDamageTypes {
    public static final ResourceKey<DamageType> PLAYER_SEISMIC_WAVE = register("player_seismic_wave");
    public static final ResourceKey<DamageType> MUTANT_SKELETON_SHATTER = register("mutant_skeleton_shatter");
    public static final ResourceKey<DamageType> MUTANT_ZOMBIE_SEISMIC_WAVE = register("mutant_zombie_seismic_wave");
    public static final ResourceKey<DamageType> PIERCING_MOB_ATTACK = register("piercing_mob_attack");
    public static final ResourceKey<DamageType> ENDERSOUL_FRAGMENT_EXPLOSION = register("endersoul_fragment_explosion");

    private static ResourceKey<DamageType> register(String path) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, MutantMonsters.id(path));
    }

    public static void bootstrap(BootstrapContext<DamageType> context) {
        // Reuse vanilla death message ids ("player", "mob", "thrown") for these damage types.
        context.register(PLAYER_SEISMIC_WAVE, new DamageType("player", 0.1F));
        context.register(MUTANT_SKELETON_SHATTER, new DamageType("mob", 0.1F));
        context.register(MUTANT_ZOMBIE_SEISMIC_WAVE, new DamageType("mob", 0.1F));
        context.register(PIERCING_MOB_ATTACK, new DamageType("mob", 0.1F));
        context.register(ENDERSOUL_FRAGMENT_EXPLOSION, new DamageType("thrown", 0.1F));
    }
}
