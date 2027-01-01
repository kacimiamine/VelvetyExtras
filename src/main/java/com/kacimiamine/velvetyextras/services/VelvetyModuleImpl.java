package com.kacimiamine.velvetyextras.services;

import com.kacimiamine.velvetyextras.VelvetyExtras;
import com.kacimiamine.velvetyextras.config.VelvetyConfigManager;
import com.kacimiamine.velvetyextras.util.MessageType;
import com.kacimiamine.velvetyextras.util.MessageUtils;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;

import java.io.File;

public abstract class VelvetyModuleImpl implements VelvetyModule, Listener {

    private final VelvetyConfigManager configManager = VelvetyExtras.configManager();
    private YamlConfiguration config;

    public abstract String name();

    public abstract String configName();

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    @Override
    public void enable() {
        initConfig();
        if (!this.enabled) return;
        Bukkit.getPluginManager().registerEvents(this, VelvetyExtras.instance());
        if(configManager.logModulesStatus) MessageUtils.log(MessageType.SUCCESS, this.name() + " module is enabled");
    }

    @Override
    public void disable() {
        HandlerList.unregisterAll(this);
        if(configManager.logModulesStatus) MessageUtils.log(MessageType.SUCCESS, this.name() + " module is disabled");
    }

    private void initConfig() {
        this.config = new YamlConfiguration();
        File configPath = new File(configManager.getModulesConfigFolder(), this.configName());
        configManager.loadConfig(config, configPath);
        this.loadConfigValues();
        configManager.saveConfig(config, configPath);
    }

    protected boolean getBoolean(String path, boolean def) {
        return configManager.getBoolean(config, path, def);
    }

    protected int getInt(String path, int def) {
        return configManager.getInt(config, path, def);
    }

    protected double getDouble(String path, double def) {
        return configManager.getDouble(config, path, def);
    }

    protected String getString(String path, String def) {
        return configManager.getString(config, path, def);
    }

    // CONFIG
    protected boolean enabled = true;
    protected void loadConfigValues() {
        this.enabled = getBoolean("enabled", enabled);
    }
}
