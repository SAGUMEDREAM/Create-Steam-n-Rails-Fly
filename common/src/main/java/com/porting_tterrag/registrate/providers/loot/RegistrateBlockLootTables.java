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

package com.porting_tterrag.registrate.providers.loot;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;

public class RegistrateBlockLootTables {
    public <T extends Block> void dropWhenSilkTouch(T block) {
    }

    public <T extends Block> void add(T block, LootTable.Builder table) {
    }

    public LootPool.Builder applyExplosionCondition(Block block, LootPool.Builder builder) {
        return builder;
    }

    public <T extends Block> void dropOther(T block, Block drop) {
    }

    public LootTable.Builder createDoorTable(Block block) {
        return LootTable.lootTable();
    }
}
