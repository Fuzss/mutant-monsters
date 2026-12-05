package fuzs.mutantmonsters.common.client.renderer.rendertype;

import com.mojang.renderpearl.api.pipeline.*;
import fuzs.mutantmonsters.common.MutantMonsters;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.resources.Identifier;

public final class ModRenderTypes {
    private static final BlendFunction ALPHA_BLEND_FUNCTION = new BlendFunction(BlendFactor.SRC_ALPHA,
            BlendFactor.ONE_MINUS_SRC_ALPHA);
    /**
     * @see RenderPipelines#ENERGY_SWIRL_SNIPPET
     */
    private static final RenderPipeline.Snippet ENERGY_SWIRL_SNIPPET = RenderPipeline.builder(RenderPipelines.ENERGY_SWIRL_SNIPPET)
            .buildSnippet();
    /**
     * @see RenderPipelines#ENERGY_SWIRL
     */
    public static final RenderPipeline ENERGY_SWIRL = RenderPipeline.builder(ENERGY_SWIRL_SNIPPET)
            .withLocation(MutantMonsters.id("pipeline/energy_swirl"))
            .withColorTargetState(new ColorTargetState(ALPHA_BLEND_FUNCTION))
            .withDepthStencilState(DepthStencilState.DEFAULT)
            .build();
    /**
     * @see RenderPipelines#OIT_ENERGY_SWIRL
     */
    public static final OitPipelineSet OIT_ENERGY_SWIRL = OitPipelineSet.builder(
            "energy_swirl/" + MutantMonsters.MOD_ID, RenderPipeline.builder(ENERGY_SWIRL_SNIPPET)).build();

    private ModRenderTypes() {
        // NO-OP
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#energySwirl(Identifier, float, float)
     */
    public static RenderType energySwirl(Identifier id, float u, float v) {
        return RenderType.create(MutantMonsters.id("energy_swirl").toString(),
                RenderSetup.builder(ENERGY_SWIRL)
                        .setOitPipelines(OIT_ENERGY_SWIRL)
                        .withTexture("Sampler0", id)
                        .setTextureTransform(new TextureTransform.OffsetTextureTransform(u, v))
                        .useOverlay()
                        .sortOnUpload()
                        .createRenderSetup());
    }
}
