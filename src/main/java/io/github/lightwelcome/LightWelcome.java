package io.github.lightwelcome;

import io.github.lightwelcome.command.ReloadCommand;
import io.github.lightwelcome.listener.JoinListener;
import io.github.lightwelcome.manager.ConfigManager;
import io.github.lightwelcome.manager.MessageManager;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class LightWelcome extends JavaPlugin {

    private ConfigManager configManager;
    private MessageManager messageManager;

    @Override
    public void onEnable() {
        configManager = new ConfigManager(this);
        configManager.load();

        messageManager = new MessageManager(configManager);

        registerCommand();
        registerListener();
    }

    @Override
    public void onDisable() {
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public MessageManager getMessageManager() {
        return messageManager;
    }

    private void registerCommand() {
        PluginCommand command = getCommand(ReloadCommand.getCommandName());
        if (command == null) {
            getLogger().severe("Comando 'lightwelcome' nao encontrado no plugin.yml");
            return;
        }
        ReloadCommand reloadCommand = new ReloadCommand(configManager, messageManager);
        command.setExecutor(reloadCommand);
        command.setTabCompleter(reloadCommand);
    }

    private void registerListener() {
        Bukkit.getPluginManager().registerEvents(
                new JoinListener(configManager, messageManager), this);
    }
}
