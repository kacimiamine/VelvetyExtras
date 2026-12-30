package com.kacimiamine.velvetyextras;

import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.plugin.java.JavaPlugin;

@SuppressWarnings("unused")
public final class VelvetyExtras extends JavaPlugin {

    private static VelvetyExtras plugin;
    private static ComponentLogger LOGGER;

    private static final String PREFIX = "<gradient:#00a8e8:#ef476f><i>[VelvetyExtras]</i></gradient> ";
    private static MiniMessage MM;

    @Override
    public void onEnable() {
        plugin = this;
        LOGGER = ComponentLogger.logger("VelvetyExtras");
        MM = MiniMessage.miniMessage();

        LOGGER.info(MM.deserialize(PREFIX + "<white>VelvetyExtras is enabled</white>"));
    }

    @Override
    public void onDisable() {
        LOGGER.info(MM.deserialize(PREFIX + "<white>VelvetyExtras is disabled</white>"));
    }

    public static VelvetyExtras instance() {
        return plugin;
    }

    public static ComponentLogger logger() {
        return LOGGER;
    }
}
