/*
 * Steam 'n' Rails
 * Copyright (c) 2026 The Railways Team
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

package com.porting;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.level.BlockAndLightGetter;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PortingClientUtil {
    @FunctionalInterface
    public interface BrightnessGetter {
        BrightnessGetter DEFAULT = (level, pos) -> {
            int sky = level.getBrightness(LightLayer.SKY, pos);
            int block = level.getBrightness(LightLayer.BLOCK, pos);
            return LightCoordsUtil.pack(block, sky);
        };

        int packedBrightness(BlockAndLightGetter level, BlockPos pos);
    }

    public static void submitShape(
            VoxelShape shape,
            PoseStack ms,
            MultiBufferSource buffer,
            int color,
            float width
    ) {
        VertexConsumer vb = buffer.getBuffer(RenderTypes.lines());

        float a = ((color >> 24) & 0xFF) / 255f;
        float r = ((color >> 16) & 0xFF) / 255f;
        float g = ((color >> 8) & 0xFF) / 255f;
        float b = (color & 0xFF) / 255f;

        PoseStack.Pose pose = ms.last();

        shape.forAllEdges((x1, y1, z1, x2, y2, z2) -> {
            float dx = (float)(x2 - x1);
            float dy = (float)(y2 - y1);
            float dz = (float)(z2 - z1);
            float len = Mth.sqrt(dx * dx + dy * dy + dz * dz);

            dx /= len;
            dy /= len;
            dz /= len;

            vb.addVertex(pose.pose(), (float)x1, (float)y1, (float)z1)
              .setColor(r, g, b, a)
              .setNormal(pose.copy(), dx, dy, dz)
              .setLineWidth(width);

            vb.addVertex(pose.pose(), (float)x2, (float)y2, (float)z2)
              .setColor(r, g, b, a)
              .setNormal(pose.copy(), dx, dy, dz)
              .setLineWidth(width);
        });
    }

    public static int getLightCoords(final BlockAndLightGetter level, final BlockPos pos) {
        return getLightCoords(BrightnessGetter.DEFAULT, level, level.getBlockState(pos), pos);
    }

    public static int getLightCoords(
            final BrightnessGetter brightnessGetter, final BlockAndLightGetter level, final BlockState state, final BlockPos pos
    ) {
        if (state.emissiveRendering(level, pos)) {
            return 15728880;
        } else {
            int packedBrightness = brightnessGetter.packedBrightness(level, pos);
            int block = block(packedBrightness);
            int blockSelfEmission = state.getLightEmission();
            return block < blockSelfEmission ? withBlock(packedBrightness, blockSelfEmission) : packedBrightness;
        }
    }

    public static int block(final int packed) {
        return packed >> 4 & 15;
    }


    public static int withBlock(final int coords, final int block) {
        return coords & 0xFF0000 | block << 4;
    }

}
