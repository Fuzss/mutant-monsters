package fuzs.mutantmonsters.common.client.renderer.pipeline;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFactor;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import fuzs.mutantmonsters.common.MutantMonsters;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public final class ModRenderPipelines {
    private static final BlendFunction ALPHA_BLEND_FUNCTION = new BlendFunction(BlendFactor.SRC_ALPHA,
            BlendFactor.ONE_MINUS_SRC_ALPHA);

    private ModRenderPipelines() {
        // NO-OP
    }

    /**
     * Similar to the vanilla pipeline, but with alpha blending instead of additive blending, so the alpha from the
     * swirl texture is respected. The OIT stage pipelines are required since the render type is routed to the improved
     * transparency phase; mirrors {@link RenderPipelines#entity(RenderPipelines.EntityParameters)}.
     *
     * @see RenderPipelines#entity(RenderPipelines.EntityParameters)
     */
    public static RenderPipeline energySwirlPipeline(@Nullable OitStage stage) {
        return RenderPipelines.dynamicPipeline(stage,
                MutantMonsters.id("energy_swirl").toString(),
                (@Nullable OitStage oitStage) -> {
                    RenderPipeline.Builder builder = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
                            .withVertexShader("core/entity")
                            .withFragmentShader("core/entity")
                            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
                            .withShaderDefine("EMISSIVE")
                            .withShaderDefine("NO_OVERLAY")
                            .withShaderDefine("NO_CARDINAL_LIGHTING")
                            .withShaderDefine("APPLY_TEXTURE_MATRIX")
                            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
                            .withVertexBinding(0, DefaultVertexFormat.ENTITY)
                            .withPrimitiveTopology(PrimitiveTopology.QUADS)
                            .withCull(false);
                    return RenderPipelines.finishDynamicPipeline(builder,
                            "energy_swirl",
                            true,
                            oitStage,
                            (RenderPipeline.Builder nonOitBuilder) -> {
                                nonOitBuilder.withColorTargetState(new ColorTargetState(ALPHA_BLEND_FUNCTION))
                                        .withDepthStencilState(DepthStencilState.DEFAULT);
                            },
                            null,
                            null,
                            MutantMonsters.MOD_ID);
                });
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#energySwirl(Identifier, float, float)
     */
    public static RenderType energySwirl(Identifier id, float u, float v) {
        return RenderType.create(MutantMonsters.id("energy_swirl").toString(),
                RenderSetup.builder(ModRenderPipelines::energySwirlPipeline)
                        .withTexture("Sampler0", id)
                        .setTextureTransform(new TextureTransform.OffsetTextureTransform(u, v))
                        .useOverlay()
                        .sortOnUpload()
                        .createRenderSetup());
    }
}
