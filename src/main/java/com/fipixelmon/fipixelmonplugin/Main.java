package com.fipixelmon.fipixelmonplugin;

import com.fipixelmon.fipixelmonplugin.comm.NetworkManager;
import org.bukkit.plugin.java.JavaPlugin;
import sun.nio.ch.Net;

public class Main extends JavaPlugin {
    public static Main INSTANCE;

    public Main(){
        INSTANCE = this;
    }

    @Override
    public void onEnable() {
        this.reloadConfig();
        NetworkManager.registerMessages();
    }

    @Override
    public void reloadConfig() {
        this.saveDefaultConfig();
        super.reloadConfig();
    }

    @Override
    public void onDisable() {
        NetworkManager.registeredMessages.clear();
        NetworkManager.registeredHandlers.clear();
        NetworkManager.id = 0;
    }
}
