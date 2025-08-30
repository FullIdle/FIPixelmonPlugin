package com.fipixelmon.fipixelmonplugin.api;

import io.netty.buffer.ByteBuf;

public interface IMessage {
    void encode(ByteBuf buf);
    void decode(ByteBuf buf);
}
