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

import com.zurrtum.create.AllBlocks;
import com.zurrtum.create.content.kinetics.crank.ValveHandleBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

@SuppressWarnings({"unchecked", "rawtypes"})
public class PortingAllBlocks {
    public static final ColorCollection<ValveHandleBlock> TOOLBOX = (ColorCollection) new ColorCollection(
            AllBlocks.WHITE_TOOLBOX,
            AllBlocks.ORANGE_TOOLBOX,
            AllBlocks.MAGENTA_TOOLBOX,
            AllBlocks.LIGHT_BLUE_TOOLBOX,
            AllBlocks.YELLOW_TOOLBOX,
            AllBlocks.LIME_TOOLBOX,
            AllBlocks.PINK_TOOLBOX,
            AllBlocks.GRAY_TOOLBOX,
            AllBlocks.LIGHT_GRAY_TOOLBOX,
            AllBlocks.CYAN_TOOLBOX,
            AllBlocks.PURPLE_TOOLBOX,
            AllBlocks.BLUE_TOOLBOX,
            AllBlocks.BROWN_TOOLBOX,
            AllBlocks.GREEN_TOOLBOX,
            AllBlocks.RED_TOOLBOX,
            AllBlocks.BLACK_TOOLBOX
    );
    public static final ColorCollection<Block> WOOL = (ColorCollection) new ColorCollection(
            Blocks.WHITE_WOOL,
            Blocks.ORANGE_WOOL,
            Blocks.MAGENTA_WOOL,
            Blocks.LIGHT_BLUE_WOOL,
            Blocks.YELLOW_WOOL,
            Blocks.LIME_WOOL,
            Blocks.PINK_WOOL,
            Blocks.GRAY_WOOL,
            Blocks.LIGHT_GRAY_WOOL,
            Blocks.CYAN_WOOL,
            Blocks.PURPLE_WOOL,
            Blocks.BLUE_WOOL,
            Blocks.BROWN_WOOL,
            Blocks.GREEN_WOOL,
            Blocks.RED_WOOL,
            Blocks.BLACK_WOOL
    );
}
