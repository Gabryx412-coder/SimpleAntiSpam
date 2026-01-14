package com.simpleantialt.listeners;

import com.simpleantialt.SimpleAntiAlt;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLoginEvent;

public class LoginListener implements Listener {
    private final SimpleAntiAlt plugin;

    public LoginListener(SimpleAntiAlt plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerLogin(PlayerLoginEvent event) {
        // Bypass permesso
        if (event.getPlayer().hasPermission("simpleantialt.bypass")) {
            return;
        }

        if (!plugin.getIpManager().canJoin(event.getAddress(), event.getPlayer().getName())) {
            String kickMsg = plugin.getConfigManager().getKickMessage();
            event.disallow(PlayerLoginEvent.Result.KICK_OTHER, kickMsg);

            // Logging
            if (plugin.getConfigManager().isLoggingEnabled()) {
                plugin.getFileLogger().logBlockedAttempt(
                        event.getPlayer().getName(),
                        event.getAddress().getHostAddress()
                );
            }
        }
    }
}