package com.fipixelmon.fipixelmonplugin;

import com.fipixelmon.fipixelmonplugin.comm.NetworkManager;
import com.fipixelmon.fipixelmonplugin.listeners.BukkitListener;
import lombok.val;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

public class Main extends JavaPlugin {
    public static Main INSTANCE;
    public static Logger logger;

    public Main(){
        INSTANCE = this;
    }

    @Override
    public void onEnable() {
        //init
        logger = this.getLogger();
        val pluginManager = Bukkit.getPluginManager();


        //register
        pluginManager.registerEvents(BukkitListener.INSTANCE, this);
        NetworkManager.register();

        //load
        this.reloadConfig();
    }

    @Override
    public void reloadConfig() {
        this.saveDefaultConfig();
        super.reloadConfig();
    }

    @Override
    public void onDisable() {
        NetworkManager.unregister();
    }
}
