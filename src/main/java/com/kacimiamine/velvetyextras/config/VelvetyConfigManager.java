package com.kacimiamine.velvetyextras.config;

import com.kacimiamine.velvetyextras.VelvetyExtras;
import com.kacimiamine.velvetyextras.util.MessageType;
import com.kacimiamine.velvetyextras.util.MessageUtils;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class VelvetyConfigManager {

    private final YamlConfiguration config;
    private final File modulesConfigFolder;
    private final int version;

    public VelvetyConfigManager() {
        VelvetyExtras plugin = VelvetyExtras.instance();
        File configPath = new File(plugin.getDataFolder(), "config.yml");
        this.config = new YamlConfiguration();
        this.modulesConfigFolder = new File(plugin.getDataFolder(), "modules");
        this.version = getInt(config, "config-version", 1);
        config.set("config-version", 1);
        initConfig(config, configPath);
    }

    private void initConfig(YamlConfiguration config, File configPath) {
        loadConfig(config, configPath);
        loadConfigValues();
        saveConfig(config, configPath);
        createModulesFolder();
    }

    public void loadConfig(YamlConfiguration config, File configPath) {
        if (!configPath.exists()) return;
        try {
            config.load(configPath);
        } catch (IOException | InvalidConfigurationException e) {
            MessageUtils.log(MessageType.ERROR, "Cannot load config.yml, check for any errors.");
            throw new RuntimeException(e);
        }
    }

    public void saveConfig(YamlConfiguration config, File configPath) {
        try {
            config.save(configPath);
        } catch (IOException e) {
            MessageUtils.log(MessageType.ERROR, "Cannot save config.yml, check for any errors.");
            throw new RuntimeException(e);
        }
    }

    private void createModulesFolder() {
        if (!modulesConfigFolder.exists() && !modulesConfigFolder.mkdirs()) {
            MessageUtils.log(MessageType.ERROR, "Cannot create modules folder, check for any errors.");
        }
    }

    public File getModulesConfigFolder() {
        return this.modulesConfigFolder;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean getBoolean(YamlConfiguration config, String path, boolean def) {
        if (config.isSet(path)) return config.getBoolean(path);
        config.set(path, def);
        return def;
    }

    public double getDouble(YamlConfiguration config, String path, double def) {
        if (config.isSet(path)) return config.getDouble(path);
        config.set(path, def);
        return def;
    }

    public int getInt(YamlConfiguration config, String path, int def) {
        if (config.isSet(path)) return config.getInt(path);
        config.set(path, def);
        return def;
    }

    public String getString(YamlConfiguration config, String path, String def) {
        if (config.isSet(path)) return config.getString(path);
        config.set(path, def);
        return def;
    }

    // CONFIG
    public boolean logModulesStatus = true;
    private void loadConfigValues() {
        this.logModulesStatus = getBoolean(this.config, "log-modules-status", this.logModulesStatus);
    }
}
