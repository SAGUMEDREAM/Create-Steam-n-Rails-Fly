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

package com.zurrtum.create_fly.foundation.particle;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

public interface ICustomParticleData<T extends ParticleOptions> {
    interface Deserializer<T extends ParticleOptions> {
        T fromCommand(ParticleType<T> type, StringReader reader) throws CommandSyntaxException;

        T fromNetwork(ParticleType<T> type, FriendlyByteBuf buffer);
    }

    Deserializer<T> getDeserializer();

    MapCodec<T> getCodec(ParticleType<T> type);

    void writeToNetwork(FriendlyByteBuf buffer);

    default ParticleType<T> createType() {
        ICustomParticleData<T> self = this;
        return new ParticleType<T>(false) {
            public MapCodec<T> codec() {
                return self.getCodec(this);
            }

            @SuppressWarnings("unchecked")
            public StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec() {
                return StreamCodec.of(
                    (buf, value) -> ((ICustomParticleData<T>) value).writeToNetwork((FriendlyByteBuf) buf),
                    buf -> self.getDeserializer().fromNetwork(this, (FriendlyByteBuf) buf)
                );
            }
        };
    }
}
