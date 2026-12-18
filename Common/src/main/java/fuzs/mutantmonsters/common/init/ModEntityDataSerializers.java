package fuzs.mutantmonsters.common.init;

import fuzs.mutantmonsters.common.world.entity.MutantSkeletonBodyPart;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataSerializer;

public class ModEntityDataSerializers {
    public static final Holder.Reference<EntityDataSerializer<MutantSkeletonBodyPart.BodyPart>> BODY_PART = ModRegistry.REGISTRIES.registerEntityDataSerializer(
            "body_part",
            () -> EntityDataSerializer.forValueType(MutantSkeletonBodyPart.BodyPart.STREAM_CODEC));

    public static void bootstrap() {
        // NO-OP
    }
}
