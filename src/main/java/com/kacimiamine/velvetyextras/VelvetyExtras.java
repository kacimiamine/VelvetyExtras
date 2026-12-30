package com.kacimiamine.velvetyextras;

import com.kacimiamine.velvetyextras.config.VelvetyConfigManager;
import com.kacimiamine.velvetyextras.services.VelvetyModuleManager;
import com.kacimiamine.velvetyextras.util.MessageType;
import com.kacimiamine.velvetyextras.util.MessageUtils;
import org.bukkit.plugin.java.JavaPlugin;

@SuppressWarnings("unused")
public final class VelvetyExtras extends JavaPlugin {

    private static VelvetyExtras plugin;
    private static VelvetyConfigManager configManager;

    @Override
    public void onEnable() {
        plugin = this;
        configManager = new VelvetyConfigManager();
        VelvetyModuleManager.loadModules(this.getClassLoader());

        MessageUtils.log(MessageType.SUCCESS, "VelvetyExtras is successfully enabled");
    }

    @Override
    public void onDisable() {
        VelvetyModuleManager.unloadModules();
        MessageUtils.log(MessageType.SUCCESS, "VelvetyExtras is successfully disabled");
    }

    public static VelvetyExtras instance() {
        return plugin;
    }

    public static VelvetyConfigManager configManager() {
        return configManager;
    }
}
