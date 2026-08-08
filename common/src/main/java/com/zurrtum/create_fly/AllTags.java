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

package com.zurrtum.create_fly;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class AllTags {
    public enum AllBlockTags {
        COPYCAT_DENY("copycat_deny"),
        GIRDABLE_TRACKS("girdable_tracks"),
        MOVABLE_EMPTY_COLLIDER("movable_empty_collider"),
        NON_DOUBLE_DOOR("non_double_door"),
        SAFE_NBT("safe_nbt"),
        TRACKS("tracks"),
        WRENCH_PICKUP("wrench_pickup");

        public final TagKey<Block> tag;

        AllBlockTags(String path) {
            tag = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("create", path));
        }

        public boolean matches(Block block) {
            return block.defaultBlockState().is(tag);
        }

        public boolean matches(BlockState state) {
            return state.is(tag);
        }
    }

    public enum AllItemTags {
        CONTRAPTION_CONTROLLED("contraption_controlled"),
        SLEEPERS("sleepers"),
        TOOLBOXES("toolboxes"),
        TRACK_NUGGETS("track_nuggets"),
        TRACKS("tracks"),
        UPRIGHT_ON_BELT("upright_on_belt"),
        WRENCH("wrench");

        public final TagKey<Item> tag;

        AllItemTags(String path) {
            tag = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("create", path));
        }

        public boolean matches(Item item) {
            return item.getDefaultInstance().is(tag);
        }

        public boolean matches(ItemStack stack) {
            return stack.is(tag);
        }
    }
}
