package com.simpleantialt.managers;

import com.simpleantialt.SimpleAntiAlt;
import org.bukkit.ChatColor;
import java.util.List;

public class ConfigManager {
    private final SimpleAntiAlt plugin;

    public ConfigManager(SimpleAntiAlt plugin) {
        this.plugin = plugin;
    }

    public int getMaxAccounts() {
        return plugin.getConfig().getInt("max-accounts-per-ip", 2);
    }

    public List<String> getWhitelistedIPs() {
        return plugin.getConfig().getStringList("whitelisted-ips");
    }

    public String getKickMessage() {
        return ChatColor.translateAlternateColorCodes('&',
                plugin.getConfig().getString("messages.kick-message", "&cTroppi account collegati da questo IP!"));
    }

    public boolean isLoggingEnabled() {
        return plugin.getConfig().getBoolean("logging.enabled", true);
    }
}