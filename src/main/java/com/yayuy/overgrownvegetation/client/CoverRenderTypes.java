package com.yayuy.overgrownvegetation.client;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.RenderType;

/**
 * Depth-biased render state for the block-cover decal layer.
 *
 * <p>Cover quads deliberately coincide with baked block faces for solid and cutout-mipped
 * geometry. Tiny model-space pushes lose depth precision at medium/far distances, so the
 * decal pass uses polygon offset instead. This adjusts depth during rasterization without
 * changing vertex positions or screen-space placement.
 */
public final class CoverRenderTypes extends RenderType {

    public static final RenderType DECAL = create(
            "overgrown_vegetation_cover_decal",
            DefaultVertexFormat.BLOCK,
            VertexFormat.Mode.QUADS,
            131072,
            true,
            false,
            CompositeState.builder()
                    .setShaderState(RENDERTYPE_CUTOUT_MIPPED_SHADER)
                    .setTextureState(BLOCK_SHEET_MIPPED)
                    .setTransparencyState(NO_TRANSPARENCY)
                    .setDepthTestState(LEQUAL_DEPTH_TEST)
                    .setCullState(CULL)
                    .setLightmapState(LIGHTMAP)
                    .setOverlayState(OVERLAY)
                    .setLayeringState(POLYGON_OFFSET_LAYERING)
                    .setWriteMaskState(COLOR_DEPTH_WRITE)
                    .createCompositeState(true));

    private CoverRenderTypes(String name, VertexFormat format, VertexFormat.Mode mode, int bufferSize,
                             boolean affectsCrumbling, boolean sortOnUpload, Runnable setup, Runnable clear) {
        super(name, format, mode, bufferSize, affectsCrumbling, sortOnUpload, setup, clear);
    }
}
