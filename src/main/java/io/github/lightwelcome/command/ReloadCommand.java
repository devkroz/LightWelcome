package io.github.lightwelcome.command;

import io.github.lightwelcome.manager.ConfigManager;
import io.github.lightwelcome.manager.MessageManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.List;

public class ReloadCommand implements CommandExecutor, TabCompleter {

    private static final String PERMISSION = "lightwelcome.admin";
    private static final String COMMAND_NAME = "lightwelcome";
    private static final String SUBCOMMAND_RELOAD = "reload";

    private final ConfigManager configManager;
    private final MessageManager messageManager;

    public ReloadCommand(ConfigManager configManager, MessageManager messageManager) {
        this.configManager = configManager;
        this.messageManager = messageManager;
    }

    public static String getCommandName() {
        return COMMAND_NAME;
    }

    public static String getCommandPermission() {
        return PERMISSION;
    }

    public static String getSubcommandReload() {
        return SUBCOMMAND_RELOAD;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!sender.hasPermission(PERMISSION)) {
            messageManager.send(sender, configManager.getNoPermissionMessage());
            return true;
        }

        if (args.length == 1 && SUBCOMMAND_RELOAD.equalsIgnoreCase(args[0])) {
            configManager.load();
            messageManager.send(sender, configManager.getReloadMessage());
            return true;
        }

        sender.sendMessage("Uso: /" + command.getName() + " reload");
        return true;
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        if (!sender.hasPermission(PERMISSION)) {
            return Collections.emptyList();
        }
        if (args.length != 1) {
            return Collections.emptyList();
        }
        return Collections.singletonList(SUBCOMMAND_RELOAD);
    }
}
