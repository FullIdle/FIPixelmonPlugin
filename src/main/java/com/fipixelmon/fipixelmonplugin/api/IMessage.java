package com.fipixelmon.fipixelmonplugin.api;

import io.netty.buffer.ByteBuf;

public interface IMessage {
    default void encode(ByteBuf buf) {
        throw new UnsupportedOperationException();
    }

    default void decode(ByteBuf buf) {
        throw new UnsupportedOperationException();
    }
}
