package fuzs.mutantmonsters.common.init;

import fuzs.mutantmonsters.common.MutantMonsters;
import fuzs.mutantmonsters.common.world.level.SeismicWave;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentRegistry;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentType;
import fuzs.puzzleslib.common.api.network.v4.PlayerSet;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypeIds;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ModAttachmentTypes {
    public static final DataAttachmentType<Entity, List<SeismicWave>> SEISMIC_WAVE = DataAttachmentRegistry.<List<SeismicWave>>entityBuilder()
            .defaultValue(EntityTypeIds.PLAYER, Collections.emptyList())
            .build(MutantMonsters.id("seismic_waves"));
    public static final DataAttachmentType<Entity, Optional<Boolean>> LEFT_SHOULDER_CREEPER_MINION = DataAttachmentRegistry.<Optional<Boolean>>entityBuilder()
            .defaultValue(EntityTypeIds.PLAYER, Optional.empty())
            .networkSynchronized(ByteBufCodecs.BOOL.apply(ByteBufCodecs::optional), PlayerSet::nearEntity)
            .build(MutantMonsters.id("left_shoulder_creeper_minion"));
    public static final DataAttachmentType<Entity, Optional<Boolean>> RIGHT_SHOULDER_CREEPER_MINION = DataAttachmentRegistry.<Optional<Boolean>>entityBuilder()
            .defaultValue(EntityTypeIds.PLAYER, Optional.empty())
            .networkSynchronized(ByteBufCodecs.BOOL.apply(ByteBufCodecs::optional), PlayerSet::nearEntity)
            .build(MutantMonsters.id("right_shoulder_creeper_minion"));

    public static void bootstrap() {
        // NO-OP
    }
}
