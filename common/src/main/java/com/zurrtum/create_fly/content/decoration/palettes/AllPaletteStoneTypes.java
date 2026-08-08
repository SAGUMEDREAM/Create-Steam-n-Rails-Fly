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

package com.zurrtum.create_fly.content.decoration.palettes;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.function.Supplier;

public enum AllPaletteStoneTypes {
    ANDESITE(Blocks.ANDESITE),
    ASURINE(Blocks.DEEPSLATE),
    CALCITE(Blocks.CALCITE),
    CRIMSITE(Blocks.TUFF),
    DEEPSLATE(Blocks.DEEPSLATE),
    DIORITE(Blocks.DIORITE),
    DRIPSTONE(Blocks.DRIPSTONE_BLOCK),
    GRANITE(Blocks.GRANITE),
    LIMESTONE(Blocks.CALCITE),
    OCHRUM(Blocks.YELLOW_TERRACOTTA),
    SCORIA(Blocks.BLACKSTONE),
    SCORCHIA(Blocks.BASALT),
    TUFF(Blocks.TUFF),
    VERIDIUM(Blocks.GREEN_TERRACOTTA);

    private final VariantSet variants;

    AllPaletteStoneTypes(Block fallback) {
        this.variants = new VariantSet(fallback);
    }

    public VariantSet getVariants() {
        return variants;
    }

    public static class VariantSet {
        public final List<Supplier<Block>> registeredBlocks;

        VariantSet(Block fallback) {
            Supplier<Block> supplier = () -> fallback;
            this.registeredBlocks = List.of(supplier, supplier, supplier, supplier, supplier, supplier);
        }
    }
}
