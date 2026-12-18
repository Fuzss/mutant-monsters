package fuzs.mutantmonsters.common.data.tags;

import fuzs.mutantmonsters.common.init.ModEntityTypes;
import fuzs.mutantmonsters.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypeIds;

public class ModEntityTypeTagsProvider extends AbstractTagsProvider<EntityType<?>> {

    public ModEntityTypeTagsProvider(DataProviderContext context) {
        super(Registries.ENTITY_TYPE, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(EntityTypeTags.IMMUNE_TO_FREEZING).add(ModEntityTypes.MUTANT_SNOW_GOLEM);
        this.tag(EntityTypeTags.IMMUNE_TO_POISON).add(ModEntityTypes.SPIDER_PIG);
        this.tag(EntityTypeTags.IMPACT_PROJECTILES).add(ModEntityTypes.THROWABLE_BLOCK);
        this.tag(EntityTypeTags.ZOMBIES).add(ModEntityTypes.MUTANT_ZOMBIE);
        this.tag(EntityTypeTags.SKELETONS).add(ModEntityTypes.MUTANT_SKELETON);
        this.tag(ModTags.EntityTypes.MUTANTS)
                .add(ModEntityTypes.MUTANT_CREEPER,
                        ModEntityTypes.MUTANT_ENDERMAN,
                        ModEntityTypes.MUTANT_SKELETON,
                        ModEntityTypes.MUTANT_SNOW_GOLEM,
                        ModEntityTypes.MUTANT_ZOMBIE);
        this.tag(ModTags.EntityTypes.SPIDER_PIG_TARGETS)
                .add(EntityTypeIds.SPIDER, EntityTypeIds.PIG);
        this.tag(ModTags.EntityTypes.SPIDER_PIG_FRIENDS)
                .add(EntityTypeIds.SPIDER, EntityTypeIds.CAVE_SPIDER);
        this.tag(ModTags.EntityTypes.ENDER_FRIENDS)
                .add(EntityTypeIds.ENDERMAN)
                .add(ModEntityTypes.ENDERSOUL_CLONE, ModEntityTypes.MUTANT_ENDERMAN)
                .addOptionalTag("c:bosses");
        this.tag(EntityTypeTags.CAN_EQUIP_SADDLE).add(ModEntityTypes.SPIDER_PIG);
        this.tag("enderzoology:concussion_immune")
                .add(ModEntityTypes.MUTANT_ENDERMAN, ModEntityTypes.ENDERSOUL_CLONE);
        this.tag(EntityTypeTags.ARTHROPOD).add(ModEntityTypes.SPIDER_PIG);
        this.tag(EntityTypeTags.FALL_DAMAGE_IMMUNE)
                .add(ModEntityTypes.SPIDER_PIG)
                .addTag(ModTags.EntityTypes.MUTANTS);
    }
}
