package fuzs.mutantmonsters.common.data.tags;

import fuzs.mutantmonsters.common.init.ModDamageTypes;
import fuzs.mutantmonsters.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;

public class ModDamageTypeTagsProvider extends AbstractTagsProvider<DamageType> {

    public ModDamageTypeTagsProvider(DataProviderContext context) {
        super(Registries.DAMAGE_TYPE, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(DamageTypeTags.BYPASSES_ARMOR)
                .add(ModDamageTypes.MUTANT_SKELETON_SHATTER,
                        ModDamageTypes.PIERCING_MOB_ATTACK,
                        ModDamageTypes.PLAYER_SEISMIC_WAVE,
                        ModDamageTypes.MUTANT_ZOMBIE_SEISMIC_WAVE,
                        ModDamageTypes.ENDERSOUL_FRAGMENT_EXPLOSION);
        this.tag(DamageTypeTags.IS_EXPLOSION).add(ModDamageTypes.ENDERSOUL_FRAGMENT_EXPLOSION);
        this.tag(ModTags.DamageTypes.MUTANT_ENDERMAN_DODGE)
                .add(DamageTypes.FALL)
                .addTag(DamageTypeTags.IS_PROJECTILE, DamageTypeTags.IS_EXPLOSION);
    }
}
