package com.simpleantialt;

import com.simpleantialt.listeners.LoginListener;
import com.simpleantialt.managers.ConfigManager;
import com.simpleantialt.managers.IPManager;
import com.simpleantialt.utils.FileLogger;
import org.bukkit.plugin.java.JavaPlugin;

public class SimpleAntiAlt extends JavaPlugin {

    private ConfigManager configManager;
    private IPManager ipManager;
    private FileLogger fileLogger;

    @Override
    public void onEnable() {
        // Inizializza Config
        saveDefaultConfig();
        this.configManager = new ConfigManager(this);

        // Inizializza Logger e Manager
        this.fileLogger = new FileLogger(this);
        this.ipManager = new IPManager(this);

        // Registra Eventi
        getServer().getPluginManager().registerEvents(new LoginListener(this), this);

        getLogger().info("SimpleAntiAlt abilitato con successo!");
    }

    public ConfigManager getConfigManager() { return configManager; }
    public IPManager getIpManager() { return ipManager; }
    public FileLogger getFileLogger() { return fileLogger; }
}