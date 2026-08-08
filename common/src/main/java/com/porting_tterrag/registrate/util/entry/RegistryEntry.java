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

package com.porting_tterrag.registrate.util.entry;

import com.porting_tterrag.registrate.util.nullness.NonNullSupplier;
import net.minecraft.resources.Identifier;

public class RegistryEntry<T> implements NonNullSupplier<T> {
    protected final Identifier id;
    protected final T value;

    public RegistryEntry(Identifier id, T value) {
        this.id = id;
        this.value = value;
    }

    public Identifier getId() {
        return id;
    }

    public Identifier getIdentifier() {
        return id;
    }

    @Override
    public T get() {
        return value;
    }

    public boolean is(T other) {
        return value == other;
    }

    public static <T> RegistryEntry<T> empty() {
        return new RegistryEntry<>(Identifier.fromNamespaceAndPath("railways", "empty"), null);
    }
}
