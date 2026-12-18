package fuzs.mutantmonsters.neoforge.data.client;

import fuzs.mutantmonsters.common.MutantMonsters;
import fuzs.mutantmonsters.common.init.ModSoundEvents;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.neoforge.api.client.data.v3.sounds.AbstractSoundProvider;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.animal.pig.PigSoundVariants;

public class ModSoundProvider extends AbstractSoundProvider {

    public ModSoundProvider(DataProviderContext context) {
        super(context);
    }

    @Override
    public void registerSounds() {
        this.add(ModSoundEvents.ENTITY_CREEPER_MINION_AMBIENT.value(),
                sound(SoundEvents.CREEPER_HURT).volume(0.6));
        this.add(ModSoundEvents.ENTITY_CREEPER_MINION_DEATH.value(), SoundEvents.CREEPER_DEATH);
        this.add(ModSoundEvents.ENTITY_CREEPER_MINION_HURT.value(), SoundEvents.CREEPER_HURT);
        this.add(ModSoundEvents.ENTITY_CREEPER_MINION_PRIMED.value(), SoundEvents.CREEPER_PRIMED);
        this.add(ModSoundEvents.ENTITY_CREEPER_MINION_EGG_HATCH.value(),
                MutantMonsters.id("entity/creeper_minion_egg_hatch"));
        this.add(ModSoundEvents.ENTITY_ENDERSOUL_CLONE_DEATH.value(), "mob/illusion_illager/mirror_move1");
        this.add(ModSoundEvents.ENTITY_ENDERSOUL_CLONE_TELEPORT.value(), SoundEvents.ENDERMAN_TELEPORT);
        this.add(ModSoundEvents.ENTITY_ENDERSOUL_FRAGMENT_EXPLODE.value(), SoundEvents.SHULKER_BULLET_HIT);
        this.add(ModSoundEvents.ENTITY_MUTANT_CREEPER_AMBIENT.value(),
                MutantMonsters.id("entity/mutant_creeper/ambient1"),
                MutantMonsters.id("entity/mutant_creeper/ambient2"),
                MutantMonsters.id("entity/mutant_creeper/ambient3"),
                MutantMonsters.id("entity/mutant_creeper/ambient4"));
        this.add(ModSoundEvents.ENTITY_MUTANT_CREEPER_CHARGE.value(),
                MutantMonsters.id("entity/mutant_creeper/charge"));
        this.add(ModSoundEvents.ENTITY_MUTANT_CREEPER_DEATH.value(),
                MutantMonsters.id("entity/mutant_creeper/death"));
        this.add(ModSoundEvents.ENTITY_MUTANT_CREEPER_HURT.value(),
                MutantMonsters.id("entity/mutant_creeper/hurt1"),
                MutantMonsters.id("entity/mutant_creeper/hurt2"));
        this.add(ModSoundEvents.ENTITY_MUTANT_CREEPER_PRIMED.value(),
                sound(SoundEvents.CREEPER_PRIMED).pitch(0.25));
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_AMBIENT.value(),
                MutantMonsters.id("entity/mutant_enderman/ambient1"),
                MutantMonsters.id("entity/mutant_enderman/ambient2"));
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_DEATH.value(),
                MutantMonsters.id("entity/mutant_enderman/death"));
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_HURT.value(),
                MutantMonsters.id("entity/mutant_enderman/hurt1"),
                MutantMonsters.id("entity/mutant_enderman/hurt2"),
                MutantMonsters.id("entity/mutant_enderman/hurt3"));
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_MORPH.value(), "mob/illusion_illager/mirror_move2");
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_SCREAM.value(),
                sound(MutantMonsters.id("entity/mutant_enderman/scream")).attenuationDistance(32));
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_STARE.value(),
                MutantMonsters.id("entity/mutant_enderman/stare"));
        this.add(ModSoundEvents.ENTITY_MUTANT_ENDERMAN_TELEPORT.value(), SoundEvents.ENDERMAN_TELEPORT);
        this.add(ModSoundEvents.ENTITY_MUTANT_SKELETON_AMBIENT.value(),
                MutantMonsters.id("entity/mutant_skeleton/ambient1"),
                MutantMonsters.id("entity/mutant_skeleton/ambient2"),
                MutantMonsters.id("entity/mutant_skeleton/ambient3"));
        this.add(ModSoundEvents.ENTITY_MUTANT_SKELETON_DEATH.value(),
                MutantMonsters.id("entity/mutant_skeleton/death"));
        this.add(ModSoundEvents.ENTITY_MUTANT_SKELETON_HURT.value(),
                MutantMonsters.id("entity/mutant_skeleton/hurt1"),
                MutantMonsters.id("entity/mutant_skeleton/hurt2"),
                MutantMonsters.id("entity/mutant_skeleton/hurt3"),
                MutantMonsters.id("entity/mutant_skeleton/hurt4"));
        this.add(ModSoundEvents.ENTITY_MUTANT_SKELETON_STEP.value(),
                MutantMonsters.id("entity/mutant_skeleton/step1"),
                MutantMonsters.id("entity/mutant_skeleton/step2"),
                MutantMonsters.id("entity/mutant_skeleton/step3"),
                MutantMonsters.id("entity/mutant_skeleton/step4"));
        this.add(ModSoundEvents.ENTITY_MUTANT_SNOW_GOLEM_DEATH.value(),
                sound(SoundEvents.SNOW_GOLEM_DEATH).pitch(0.75));
        this.add(ModSoundEvents.ENTITY_MUTANT_SNOW_GOLEM_HURT.value(),
                sound(SoundEvents.SNOW_GOLEM_HURT).pitch(0.75));
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_AMBIENT.value(),
                MutantMonsters.id("entity/mutant_zombie/ambient1"),
                MutantMonsters.id("entity/mutant_zombie/ambient2"),
                MutantMonsters.id("entity/mutant_zombie/ambient3"));
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_ATTACK.value(),
                MutantMonsters.id("entity/mutant_zombie/attack"));
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_DEATH.value(),
                MutantMonsters.id("entity/mutant_zombie/hurt1"),
                MutantMonsters.id("entity/mutant_zombie/hurt2"));
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_GRUNT.value(),
                MutantMonsters.id("entity/mutant_zombie/grunt"));
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_HURT.value(),
                MutantMonsters.id("entity/mutant_zombie/hurt1"),
                MutantMonsters.id("entity/mutant_zombie/hurt2"));
        this.add(ModSoundEvents.ENTITY_MUTANT_ZOMBIE_ROAR.value(),
                sound(MutantMonsters.id("entity/mutant_zombie/roar1")).attenuationDistance(32).weight(2),
                sound(MutantMonsters.id("entity/mutant_zombie/roar2")).attenuationDistance(32).weight(2),
                sound(MutantMonsters.id("entity/mutant_zombie/roarslow1")).attenuationDistance(32),
                sound(MutantMonsters.id("entity/mutant_zombie/roarslow2")).attenuationDistance(32));
        this.add(ModSoundEvents.ENTITY_SPIDER_PIG_AMBIENT.value(),
                SoundEvents.PIG_SOUNDS.get(PigSoundVariants.SoundSet.CLASSIC).adultSounds().ambientSound().orElseThrow().value());
        this.add(ModSoundEvents.ENTITY_SPIDER_PIG_DEATH.value(),
                SoundEvents.PIG_SOUNDS.get(PigSoundVariants.SoundSet.CLASSIC).adultSounds().deathSound().orElseThrow().value());
        this.add(ModSoundEvents.ENTITY_SPIDER_PIG_HURT.value(),
                SoundEvents.PIG_SOUNDS.get(PigSoundVariants.SoundSet.CLASSIC).adultSounds().hurtSound().orElseThrow().value());
    }
}
