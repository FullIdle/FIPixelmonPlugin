package com.fipixelmon.fipixelmonplugin.comm;

import com.fipixelmon.fipixelmonplugin.Main;
import com.fipixelmon.fipixelmonplugin.api.IMessage;
import com.fipixelmon.fipixelmonplugin.api.IMessageHandler;
import com.fipixelmon.fipixelmonplugin.comm.packetHandlers.GuiOpenCloseMessage;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import lombok.val;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

import java.util.HashMap;
import java.util.Map;


public class NetworkManager implements PluginMessageListener {
    public static final NetworkManager LISTENER = new NetworkManager();

    public static final Map<Integer, Class<? extends IMessage>> registeredMessages = new HashMap<>();
    public static final Map<Class<? extends IMessage>, IMessageHandler<? extends IMessage>> registeredHandlers = new HashMap<>();

    @SuppressWarnings("unchecked")
    @Override
    public void onPluginMessageReceived(final String channel, final Player player, final byte[] data) {
        if (!channel.equals("pixelmon")) return;
        val message = decodeMessage(Unpooled.wrappedBuffer(data));
        if (message == null) return;
        val handler = getRegisteredHandler(message.getClass());
        if (handler == null) return;
        ((IMessageHandler<IMessage>) handler).handle(message, player);
    }

    public static void sendPluginMessage(final Player player, final IMessage message) {
        player.sendPluginMessage(Main.INSTANCE, "pixelmon", encodeMessage(message));
    }

    public static byte[] encodeMessage(final IMessage message) {
        val buf = Unpooled.buffer();
        try {
            message.encode(buf);
            val result = new byte[buf.readableBytes()];
            buf.readBytes(result);
            return result;
        } finally {
            buf.release();
        }
    }

    /**
     * 更具id判断的包类型这需要进行一次注册
     */
    public static IMessage decodeMessage(final ByteBuf buf) {
        val id = buf.readUnsignedByte();
        val clazz = getRegisteredMessage(id);
        Main.INSTANCE.getLogger().warning("接收到暂未实现的包>>"+id);
        if (clazz == null) return null;
        try {
            val message = clazz.newInstance();
            message.decode(buf);
            return message;
        } catch (InstantiationException | IllegalAccessException e) {
            return null;
        }
    }

    public static void registerMessage(final Class<? extends IMessage> clazz, final int id) {
        if (registeredMessages.containsKey(id)) throw new RuntimeException("Message id already registered!");
        registeredMessages.put(id, clazz);
    }

    public static Class<? extends IMessage> getRegisteredMessage(final int id) {
        return registeredMessages.get(id);
    }

    public static <T extends IMessage, H extends IMessageHandler<T>> void registerHandler(final Class<T> clazz, final H handler) {
        if (registeredHandlers.containsKey(clazz)) throw new RuntimeException("Handler already registered!");
        registeredHandlers.put(clazz, handler);
    }

    @SuppressWarnings("unchecked")
    public static <T extends IMessage> IMessageHandler<T> getRegisteredHandler(final Class<T> clazz) {
        if (!registeredHandlers.containsKey(clazz)) {
            return null;
        }
        return (IMessageHandler<T>) registeredHandlers.get(clazz);
    }

    public static <T extends IMessage, H extends IMessageHandler<T>> void registerMessageHandler(final int id, final Class<T> clazz, final H handler) {
        registerMessage(clazz, id);
        registerHandler(clazz, handler);
    }

    public static int id = 0;


    /**
     * 具体注册查看 {@link com.pixelmonmod.pixelmon.comm.PacketRegistry#registerPackets()}
     */
    public static void register() {
        val messenger = Bukkit.getServer().getMessenger();
        val plugin = Main.INSTANCE;
        messenger.registerOutgoingPluginChannel(plugin, "pixelmon");
        messenger.registerIncomingPluginChannel(plugin, "pixelmon", LISTENER);

        registerMessage();
    }

    public static void unregister(){
        val messenger = Bukkit.getServer().getMessenger();
        val plugin = Main.INSTANCE;
        messenger.unregisterIncomingPluginChannel(plugin);
        messenger.unregisterOutgoingPluginChannel(plugin);

        NetworkManager.registeredMessages.clear();
        NetworkManager.registeredHandlers.clear();
        NetworkManager.id = 0;
    }

    public static void registerMessage() {
        //TODO 注册信息暂时没有写逻辑顺序之后再进行排序处理
        registerMessageHandler(12, GuiOpenCloseMessage.class, GuiOpenCloseMessage.Handler.INSTANCE);
    }
}
