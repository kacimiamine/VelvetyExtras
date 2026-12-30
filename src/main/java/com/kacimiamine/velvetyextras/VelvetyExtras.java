package com.kacimiamine.velvetyextras;

import com.kacimiamine.velvetyextras.command.VelvetyExtrasCommand;
import com.kacimiamine.velvetyextras.config.VelvetyConfigManager;
import com.kacimiamine.velvetyextras.services.VelvetyModuleManager;
import com.kacimiamine.velvetyextras.util.MessageType;
import com.kacimiamine.velvetyextras.util.MessageUtils;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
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

        this.getLifecycleManager().registerEventHandler(
                LifecycleEvents.COMMANDS, commands ->
                        commands.registrar().register(VelvetyExtrasCommand.createCommand())
        );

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

    public void reloadVelvetyExtrasConfig(CommandSender sender) {
        Bukkit.getScheduler().runTaskAsynchronously(this, () -> {
            VelvetyModuleManager.unloadModules();
            configManager = new VelvetyConfigManager();
            VelvetyModuleManager.loadModules(this.getClassLoader());
            sender.sendMessage(MessageUtils.convertToComponent(MessageType.SUCCESS, "VelvetyExtras config reload complete."));
        });
    }
}
