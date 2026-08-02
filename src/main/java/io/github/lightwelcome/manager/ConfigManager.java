package io.github.lightwelcome.manager;

import io.github.lightwelcome.LightWelcome;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.Objects;

public class ConfigManager {

    private static final String PATH_ENABLED = "enabled";
    private static final String PATH_PREFIX = "prefix";
    private static final String PATH_FIRST_JOIN = "messages.first-join";
    private static final String PATH_WELCOME_BACK = "messages.welcome-back";
    private static final String PATH_NO_PERMISSION = "messages.no-permission";
    private static final String PATH_RELOAD = "messages.reload";

    private final LightWelcome plugin;

    private boolean enabled;
    private String prefix;
    private String firstJoinMessage;
    private String welcomeBackMessage;
    private String noPermissionMessage;
    private String reloadMessage;

    public ConfigManager(LightWelcome plugin) {
        this.plugin = Objects.requireNonNull(plugin, "plugin");
    }

    public void load() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();
        FileConfiguration config = plugin.getConfig();

        this.enabled = config.getBoolean(PATH_ENABLED, true);
        this.prefix = config.getString(PATH_PREFIX, "");
        this.firstJoinMessage = config.getString(PATH_FIRST_JOIN, "&aBem-vindo!");
        this.welcomeBackMessage = config.getString(PATH_WELCOME_BACK, "&aBem-vindo de volta!");
        this.noPermissionMessage = config.getString(PATH_NO_PERMISSION, "&cSem permissao.");
        this.reloadMessage = config.getString(PATH_RELOAD, "&aConfiguracao recarregada!");
    }

    public boolean isEnabled() {
        return enabled;
    }

    public String getPrefix() {
        return prefix;
    }

    public String getFirstJoinMessage() {
        return firstJoinMessage;
    }

    public String getWelcomeBackMessage() {
        return welcomeBackMessage;
    }

    public String getNoPermissionMessage() {
        return noPermissionMessage;
    }

    public String getReloadMessage() {
        return reloadMessage;
    }
}
