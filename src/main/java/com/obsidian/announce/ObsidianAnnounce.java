package com.obsidian.announce;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class ObsidianAnnounce extends JavaPlugin implements CommandExecutor {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        if (getCommand("announce") != null) {
            getCommand("announce").setExecutor(this);
        }
        getLogger().info("Obsidian Announce has been enabled!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("obsidian.announce")) {
            sender.sendMessage(color(getConfig().getString("messages.no-permission", "&cWala kang permission gamitin ito.")));
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(color(getConfig().getString("messages.usage", "&cUsage: /announce <message>")));
            return true;
        }

        String rawMessage = String.join(" ", args);
        String formattedMessage = color(rawMessage);

        String screenSubtitle = color(getConfig().getString("screen-title", "&5ᴏʙsɪᴅɪᴀɴ"));
        int fadeIn = getConfig().getInt("title-timing.fade-in", 10);
        int stay = getConfig().getInt("title-timing.stay", 60);
        int fadeOut = getConfig().getInt("title-timing.fade-out", 20);

        String chatHeader = color(getConfig().getString("chat-format.header", "&5ᴏʙsɪᴅɪᴀɴ"));
        String chatMessage = color(getConfig().getString("chat-format.message", "&f%message%")).replace("%message%", formattedMessage);

        boolean playSound = getConfig().getBoolean("sound.enabled", true);

        // 1. SA SCREEN: Empty main title, maliit na Dark Purple "ᴏʙsɪᴅɪᴀɴ" sa subtitle
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendTitle("", screenSubtitle, fadeIn, stay, fadeOut);
            if (playSound) {
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1.0f, 1.2f);
            }
        }

        // 2. SA CHAT: Buong announcement message
        Bukkit.broadcastMessage("");
        Bukkit.broadcastMessage(chatHeader);
        Bukkit.broadcastMessage(chatMessage);
        Bukkit.broadcastMessage("");

        return true;
    }

    private String color(String text) {
        return ChatColor.translateAlternateColorCodes('&', text);
    }
}
