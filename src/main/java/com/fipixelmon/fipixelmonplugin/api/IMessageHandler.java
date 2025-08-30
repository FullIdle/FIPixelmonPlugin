package com.fipixelmon.fipixelmonplugin.api;

import org.bukkit.entity.Player;

/**
 * 类似 {@link net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler}
 */
public interface IMessageHandler<T extends IMessage> {
    void handle(T message, Player player);
}
