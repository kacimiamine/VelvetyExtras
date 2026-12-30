package com.kacimiamine.velvetyextras;

import com.kacimiamine.velvetyextras.util.MessageUtils;
import org.bukkit.plugin.java.JavaPlugin;

@SuppressWarnings("unused")
public final class VelvetyExtras extends JavaPlugin {

    private static VelvetyExtras plugin;

    @Override
    public void onEnable() {
        plugin = this;

        MessageUtils.log(MessageUtils.MessageType.SUCCESS, "VelvetyExtras is successfully enabled");
    }

    @Override
    public void onDisable() {
        MessageUtils.log(MessageUtils.MessageType.SUCCESS, "VelvetyExtras is successfully disabled");
    }

    public static VelvetyExtras instance() {
        return plugin;
    }
}
