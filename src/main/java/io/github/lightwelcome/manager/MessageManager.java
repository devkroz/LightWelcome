package io.github.lightwelcome.manager;

import io.github.lightwelcome.util.ColorUtil;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;

public class MessageManager {

    private static final String PLACEHOLDER_PLAYER = "<player>";

    private final ConfigManager configManager;

    public MessageManager(ConfigManager configManager) {
        this.configManager = configManager;
    }

    public Component build(String message, String playerName) {
        String processed = ColorUtil.replace(message, PLACEHOLDER_PLAYER, playerName);
        return ColorUtil.parse(configManager.getPrefix(), processed);
    }

    public void send(CommandSender sender, String message) {
        sender.sendMessage(ColorUtil.parse(configManager.getPrefix(), message));
    }
}
