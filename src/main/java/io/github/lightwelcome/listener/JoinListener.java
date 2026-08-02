package io.github.lightwelcome.listener;

import io.github.lightwelcome.manager.ConfigManager;
import io.github.lightwelcome.manager.MessageManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinListener implements Listener {

    private final ConfigManager configManager;
    private final MessageManager messageManager;

    public JoinListener(ConfigManager configManager, MessageManager messageManager) {
        this.configManager = configManager;
        this.messageManager = messageManager;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (!configManager.isEnabled()) {
            return;
        }

        String playerName = event.getPlayer().getName();
        boolean firstJoin = !event.getPlayer().hasPlayedBefore();

        String message = firstJoin
                ? configManager.getFirstJoinMessage()
                : configManager.getWelcomeBackMessage();

        event.joinMessage(messageManager.build(message, playerName));
    }
}
