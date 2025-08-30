package com.fipixelmon.fipixelmonplugin.comm.packetHandlers;

import com.fipixelmon.fipixelmonplugin.api.IMessage;
import com.fipixelmon.fipixelmonplugin.api.IMessageHandler;
import io.netty.buffer.ByteBuf;
import org.bukkit.entity.Player;

/**
 * {@link com.pixelmonmod.pixelmon.comm.packetHandlers.GuiOpenClose}
 */
public class GuiOpenCloseMessage implements IMessage {
    public boolean isOpen;

    public GuiOpenCloseMessage() {
    }

    public GuiOpenCloseMessage(final boolean isOpen) {
        this.isOpen = isOpen;
    }

    @Override
    public void decode(ByteBuf buf) {
        this.isOpen = buf.readBoolean();
    }

    public static class Handler implements IMessageHandler<GuiOpenCloseMessage> {
        public static final Handler INSTANCE = new Handler();

        @Override
        public void handle(GuiOpenCloseMessage message, Player player) {
            //TODO
            System.out.println("玩家" + player.getName() + "gui信息包触发，内容>>" + message.isOpen);
        }
    }
}
