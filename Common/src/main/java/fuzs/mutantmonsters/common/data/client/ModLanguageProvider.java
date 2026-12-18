package fuzs.mutantmonsters.common.data.client;

import fuzs.mutantmonsters.common.MutantMonsters;
import fuzs.mutantmonsters.common.client.gui.screens.CreeperMinionTrackerScreen;
import fuzs.mutantmonsters.common.data.advancements.ModAdvancementProvider;
import fuzs.mutantmonsters.common.init.ModBlocks;
import fuzs.mutantmonsters.common.init.ModCreativeModeTabs;
import fuzs.mutantmonsters.common.init.ModEntityTypes;
import fuzs.mutantmonsters.common.init.ModItems;
import fuzs.mutantmonsters.common.init.ModMobEffects;
import fuzs.mutantmonsters.common.init.ModSoundEvents;
import fuzs.mutantmonsters.common.world.item.ArmorBlockItem;
import fuzs.mutantmonsters.common.world.item.SkeletonArmorItem;
import fuzs.puzzleslib.common.api.client.data.v3.language.AbstractLanguageProvider;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;

public class ModLanguageProvider extends AbstractLanguageProvider {

    public ModLanguageProvider(DataProviderContext context) {
        super(context);
    }

    @Override
    public void addTranslations() {
        this.add(ModCreativeModeTabs.CREATIVE_MODE_TAB.value(), MutantMonsters.MOD_NAME);
        this.add(ModBlocks.MUTANT_SKELETON_SKULL.value(), "Mutant Skeleton Skull");
        this.add(ModEntityTypes.BODY_PART.value(), "Body Part");
        this.add(ModEntityTypes.CREEPER_MINION.value(), "Creeper Minion");
        this.add(ModEntityTypes.CREEPER_MINION_EGG.value(), "Creeper Minion Egg");
        this.add(ModEntityTypes.ENDERSOUL_CLONE.value(), "Endersoul Clone");
        this.add(ModEntityTypes.ENDERSOUL_FRAGMENT.value(), "Endersoul Fragment");
        this.add(ModEntityTypes.MUTANT_ARROW.value(), "Mutant Arrow");
        this.add(ModEntityTypes.MUTANT_CREEPER.value(), "Mutant Creeper");
        this.add(ModEntityTypes.MUTANT_ENDERMAN.value(), "Mutant Enderman");
        this.add(ModEntityTypes.MUTANT_SKELETON.value(), "Mutant Skeleton");
        this.add(ModEntityTypes.MUTANT_SNOW_GOLEM.value(), "Mutant Snow Golem");
        this.add(ModEntityTypes.MUTANT_ZOMBIE.value(), "Mutant Zombie");
        this.add(ModEntityTypes.SKULL_SPIRIT.value(), "Skull Spirit");
        this.add(ModEntityTypes.SPIDER_PIG.value(), "Spider Pig");
        this.add(ModEntityTypes.THROWABLE_BLOCK.value(), "Throwable Block");
        this.add(CreeperMinionTrackerScreen.HEALTH_COMPONENT, "Health");
        this.add(CreeperMinionTrackerScreen.EXPLOSION_COMPONENT, "Explosion");
        this.add(CreeperMinionTrackerScreen.CONTINUOUS_EXPLOSION_COMPONENT, "Continuous");
        this.add(CreeperMinionTrackerScreen.ONE_TIME_EXPLOSION_COMPONENT, "One-Time");
        this.add(CreeperMinionTrackerScreen.BLAST_RADIUS_COMPONENT, "Blast Radius");
        this.add(CreeperMinionTrackerScreen.SHOW_NAME_COMPONENT, "Always Show Name");
        this.add(CreeperMinionTrackerScreen.DESTROY_BLOCKS_COMPONENT, "Destroy Blocks");
        this.add(CreeperMinionTrackerScreen.RIDE_ON_SHOULDER_COMPONENT, "Ride On Shoulder");
        this.addSpawnEgg(ModItems.CREEPER_MINION_SPAWN_EGG.value(), "Creeper Minion");
        this.addSpawnEgg(ModItems.MUTANT_CREEPER_SPAWN_EGG.value(), "Mutant Creeper");
        this.addSpawnEgg(ModItems.MUTANT_ENDERMAN_SPAWN_EGG.value(), "Mutant Enderman");
        this.addSpawnEgg(ModItems.MUTANT_SKELETON_SPAWN_EGG.value(), "Mutant Skeleton");
        this.addSpawnEgg(ModItems.MUTANT_SNOW_GOLEM_SPAWN_EGG.value(), "Mutant Snow Golem");
        this.addSpawnEgg(ModItems.MUTANT_ZOMBIE_SPAWN_EGG.value(), "Mutant Zombie");
        this.addSpawnEgg(ModItems.SPIDER_PIG_SPAWN_EGG.value(), "Spider Pig");
        this.add(ModItems.CREEPER_MINION_TRACKER.value(), "Creeper Minion Tracker");
        this.add(ModItems.CREEPER_MINION_TRACKER.value(), "tame_success", "%1$s was tamed by %2$s");
        this.add(ModItems.CREEPER_SHARD.value(), "Creeper Shard");
        this.add(ModItems.HULK_HAMMER.value(), "Hulk Hammer");
        this.add(ModItems.ENDERSOUL_HAND.value(), "Endersoul Hand");
        this.add(ModItems.ENDERSOUL_HAND.value(), "teleport_failed", "Unable to teleport to location");
        this.add(ModItems.MUTANT_SKELETON_ARMS.value(), "Mutant Skeleton Arms");
        this.add(ModItems.MUTANT_SKELETON_LIMB.value(), "Mutant Skeleton Limb");
        this.add(ModItems.MUTANT_SKELETON_PELVIS.value(), "Mutant Skeleton Pelvis");
        this.add(ModItems.MUTANT_SKELETON_RIB_CAGE.value(), "Mutant Skeleton Rib Cage");
        this.add(ModItems.MUTANT_SKELETON_RIB.value(), "Mutant Skeleton Rib");
        this.add(ModItems.MUTANT_SKELETON_SHOULDER_PAD.value(), "Mutant Skeleton Shoulder Pad");
        this.add(ModItems.MUTANT_SKELETON_CHESTPLATE.value(), "Mutant Skeleton Chestplate");
        this.add(ModItems.MUTANT_SKELETON_LEGGINGS.value(), "Mutant Skeleton Leggings");
        this.add(ModItems.MUTANT_SKELETON_BOOTS.value(), "Mutant Skeleton Boots");
        this.add(ModItems.CHEMICAL_X.value(), "Chemical X");
        this.add(((ArmorBlockItem) ModItems.MUTANT_SKELETON_SKULL.value()).getDescriptionComponent(),
                "Unlocks multishot for bows.");
        this.add(((SkeletonArmorItem) ModItems.MUTANT_SKELETON_CHESTPLATE.value()).getDescriptionComponent(),
                "Unlocks quick draw for bows.");
        this.add(((SkeletonArmorItem) ModItems.MUTANT_SKELETON_LEGGINGS.value()).getDescriptionComponent(),
                "Grants increased speed to the wearer.");
        this.add(((SkeletonArmorItem) ModItems.MUTANT_SKELETON_BOOTS.value()).getDescriptionComponent(),
                "Grants increased jump height to the wearer.");
        this.add(ModMobEffects.CHEMICAL_X.value(), "Chemical X");
        this.add(ModSoundEvents.ENTITY_CREEPER_MINION_AMBIENT.value(), "Creeper Minion hisses");
        this.add(ModSoundEvents.ENTITY_CREEPER_MINION_DEATH.value(), "Creeper Minion dies");
        this.add(ModSoundEvents.ENTITY_CREEPER_MINION_HURT.value(), "Creeper Minion hurts");
        this.add(ModSoundEvents.ENTITY_CREEPER_MINION_PRIMED.value(), "Creeper Minion primes");
        this.add(ModSoundEvents.ENTITY_CREEPER_MINION_EGG_HATCH.value(), "Creeper Minion Egg hatches");
        this.add(ModSoundEvents.ENTITY_ENDERSOUL_CLONE_DEATH.value(), "Endersoul Clone dies");
        this.add(ModSoundEvents.ENTITY_ENDERSOUL_CLONE_TELEPORT.value(), "Endersoul Clone teleports");
        this.add(ModSoundEvents.ENTITY_ENDERSOUL_FRAGMENT_EXPLODE.value(),
                "Endersoul Fragment explodes");
        this.add(ModSoundEvents.ENTITY_MUTANT_CREEPER_AMBIENT.value(), "Mutant Creeper hisses");
        this.add(ModSoundEvents.ENTITY_MUTANT_CREEPER_CHARGE.value(), "Mutant Creeper charges");
        this.add(ModSoundEvents.ENTITY_MUTANT_CREEPER_DEATH.value(), "Mutant Creeper dies");
        this.add(ModSoundEvents.ENTITY_MUTANT_CREEPER_HURT.value(), "Mutant Creeper hurts");
        this.add(ModSoundEvents.ENTITY_MUTANT_CREEPER_PRIMED.value(), "Mutant Creeper primes");
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_AMBIENT.value(), "Mutant Enderman breathes");
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_DEATH.value(), "Mutant Enderman dies");
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_HURT.value(), "Mutant Enderman hurts");
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_MORPH.value(), "Mutant Enderman morphs");
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_SCREAM.value(), "Mutant Enderman screams");
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_STARE.value(), "Mutant Enderman cries out");
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_TELEPORT.value(), "Mutant Enderman teleports");
        this.add(ModSoundEvents.ENTITY_MUTANT_SKELETON_AMBIENT.value(), "Mutant Skeleton rattles");
        this.add(ModSoundEvents.ENTITY_MUTANT_SKELETON_DEATH.value(), "Mutant Skeleton dies");
        this.add(ModSoundEvents.ENTITY_MUTANT_SKELETON_HURT.value(), "Mutant Skeleton hurts");
        this.add(ModSoundEvents.ENTITY_MUTANT_SKELETON_STEP.value(), "Footsteps");
        this.add(ModSoundEvents.ENTITY_MUTANT_SNOW_GOLEM_DEATH.value(), "Mutant Snow Golem dies");
        this.add(ModSoundEvents.ENTITY_MUTANT_SNOW_GOLEM_HURT.value(), "Mutant Snow Golem hurts");
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_AMBIENT.value(), "Mutant Zombie grumbles");
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_ATTACK.value(), "Mutant Zombie attacks");
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_DEATH.value(), "Mutant Zombie dies");
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_GRUNT.value(), "Mutant Zombie grunts");
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_HURT.value(), "Mutant Zombie hurts");
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_ROAR.value(), "Mutant Zombie roars");
        this.add(ModSoundEvents.ENTITY_SPIDER_PIG_AMBIENT.value(), "Spider Pig oinks");
        this.add(ModSoundEvents.ENTITY_SPIDER_PIG_DEATH.value(), "Spider Pig dies");
        this.add(ModSoundEvents.ENTITY_SPIDER_PIG_HURT.value(), "Spider Pig hurts");
        this.add(ModAdvancementProvider.ROOT_ADVANCEMENT.title(), MutantMonsters.MOD_NAME);
        this.add(ModAdvancementProvider.ROOT_ADVANCEMENT.description(),
                "Mutant creatures and beasts to face off against. Will you triumph, or will you perish?");
        this.add(ModAdvancementProvider.BURN_ZOMBIE_BURN_ADVANCEMENT.title(), "Burn Zombie Burn");
        this.add(ModAdvancementProvider.BURN_ZOMBIE_BURN_ADVANCEMENT.description(),
                "Use a flint and steel to light a mutant zombie on fire when it's down");
        this.add(ModAdvancementProvider.FROSTY_THE_SNOW_GOLEM_ADVANCEMENT.title(), "Frosty the Snow Golem");
        this.add(ModAdvancementProvider.FROSTY_THE_SNOW_GOLEM_ADVANCEMENT.description(),
                "Create a Mutant Snow Golem using Chemical X");
        this.add(ModAdvancementProvider.GUNPOWDER_SPICE_ADVANCEMENT.title(), "Gunpowder, spice...");
        this.add(ModAdvancementProvider.GUNPOWDER_SPICE_ADVANCEMENT.description(),
                "...and everything nice. Obtain a potion of Chemical X.");
        this.add(ModAdvancementProvider.HULK_SMASH_ADVANCEMENT.title(), "Hulk Smash!");
        this.add(ModAdvancementProvider.HULK_SMASH_ADVANCEMENT.description(),
                "Kill a Mutant Zombie using a Hulk Hammer");
        this.add(ModAdvancementProvider.NO_BONES_ABOUT_IT_ADVANCEMENT.title(), "No Bones About It");
        this.add(ModAdvancementProvider.NO_BONES_ABOUT_IT_ADVANCEMENT.description(),
                "Kill a Mutant Skeleton using a crossbow while wearing a full set of Mutant Skeleton armor");
        this.add(ModAdvancementProvider.SPIDER_PIG_SPIDER_PIG_ADVANCEMENT.title(), "Spider-Pig, Spider-Pig...");
        this.add(ModAdvancementProvider.SPIDER_PIG_SPIDER_PIG_ADVANCEMENT.description(),
                "Feed a Pig a Fermented Spider Eye and throw Chemical X at it");
        this.add(ModAdvancementProvider.YOU_DA_BOMBY_ADVANCEMENT.title(), "You da Bomby");
        this.add(ModAdvancementProvider.YOU_DA_BOMBY_ADVANCEMENT.description(),
                "Hatch a Creeper Minion from its egg");
    }
}
