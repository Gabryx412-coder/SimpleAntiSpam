package com.simpleantialt.utils;

import com.simpleantialt.SimpleAntiAlt;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileLogger {
    private final SimpleAntiAlt plugin;
    private final File logFile;
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public FileLogger(SimpleAntiAlt plugin) {
        this.plugin = plugin;
        this.logFile = new File(plugin.getDataFolder(), "blocked_attempts.log");
        if (!logFile.exists()) {
            try {
                plugin.getDataFolder().mkdirs();
                logFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void logBlockedAttempt(String player, String ip) {
        try (PrintWriter out = new PrintWriter(new FileWriter(logFile, true))) {
            String timestamp = dtf.format(LocalDateTime.now());
            out.println(String.format("[%s] BLOCKED: Player=%s | IP=%s", timestamp, player, ip));
        } catch (IOException e) {
            plugin.getLogger().warning("Impossibile scrivere nel file di log!");
        }
    }
}