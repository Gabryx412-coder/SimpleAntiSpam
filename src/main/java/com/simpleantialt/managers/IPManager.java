package com.simpleantialt.managers;

import com.simpleantialt.SimpleAntiAlt;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.net.InetAddress;

public class IPManager {
    private final SimpleAntiAlt plugin;

    public IPManager(SimpleAntiAlt plugin) {
        this.plugin = plugin;
    }

    public boolean canJoin(InetAddress address, String playerName) {
        String ip = address.getHostAddress();

        // Controllo Whitelist
        if (plugin.getConfigManager().getWhitelistedIPs().contains(ip)) {
            return true;
        }

        // Conteggio player online con lo stesso IP
        long count = Bukkit.getOnlinePlayers().stream()
                .filter(p -> p.getAddress().getAddress().getHostAddress().equals(ip))
                .filter(p -> !p.getName().equalsIgnoreCase(playerName))
                .count();

        return count < plugin.getConfigManager().getMaxAccounts();
    }
}