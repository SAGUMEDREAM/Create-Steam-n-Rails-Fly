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

package com.porting_tterrag.registrate.builders;

import com.porting_tterrag.registrate.util.entry.BlockEntry;
import com.porting_tterrag.registrate.Registrate;
import com.porting_tterrag.registrate.util.entry.BlockEntityEntry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.lang.reflect.Constructor;
import java.util.Arrays;

public class BlockEntityBuilder<T extends BlockEntity, P> extends AbstractBuilder<BlockEntityType<T>, P, BlockEntityBuilder<T, P>> {
    @FunctionalInterface
    public interface BlockEntityFactory<T extends BlockEntity> {
        T create(BlockEntityType<?> type, BlockPos pos, BlockState state);
    }

    private final BlockEntityFactory<T> factory;
    private Block[] validBlocks = new Block[0];

    public BlockEntityBuilder(Registrate owner, String name, BlockEntityFactory<T> factory) {
        super(owner, name, null);
        this.factory = factory;
    }

    public BlockEntityBuilder<T, P> validBlocks(BlockEntry<?>... entries) {
        validBlocks = java.util.Arrays.stream(entries).map(BlockEntry::get).toArray(Block[]::new);
        return this;
    }

    public BlockEntityBuilder<T, P> renderer(java.util.function.Supplier<?> renderer) {
        return this;
    }

    public BlockEntityEntry<T> register() {
        BlockEntityType<T> type = createType();
        owner.registerVanilla(BuiltInRegistries.BLOCK_ENTITY_TYPE, name, type);
        return new BlockEntityEntry<>(owner.id(name), type);
    }

    @SuppressWarnings("unchecked")
    private BlockEntityType<T> createType() {
        try {
            BlockEntityType<?>[] typeRef = new BlockEntityType<?>[1];
            Class<?> supplierClass = Arrays.stream(BlockEntityType.class.getDeclaredClasses())
                .filter(Class::isInterface)
                .filter(clazz -> Arrays.stream(clazz.getDeclaredMethods())
                    .anyMatch(method -> method.getParameterCount() == 2
                        && method.getParameterTypes()[0] == BlockPos.class
                        && method.getParameterTypes()[1] == BlockState.class))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Unable to locate BlockEntityType supplier interface"));
            Object supplier = java.lang.reflect.Proxy.newProxyInstance(
                supplierClass.getClassLoader(),
                new Class<?>[]{supplierClass},
                (proxy, method, args) -> factory.create(typeRef[0], (BlockPos) args[0], (BlockState) args[1])
            );
            Constructor<BlockEntityType> constructor = (Constructor<BlockEntityType>) Arrays.stream(BlockEntityType.class.getDeclaredConstructors())
                .filter(candidate -> {
                    Class<?>[] parameterTypes = candidate.getParameterTypes();
                    return parameterTypes.length == 2
                        && parameterTypes[0] == supplierClass
                        && java.util.Set.class.isAssignableFrom(parameterTypes[1]);
                })
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Unable to locate BlockEntityType constructor"));
            constructor.setAccessible(true);
            BlockEntityType<T> type = (BlockEntityType<T>) constructor.newInstance(supplier, java.util.Set.of(validBlocks));
            typeRef[0] = type;
            return type;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unable to create block entity type " + owner.id(name), e);
        }
    }
}
