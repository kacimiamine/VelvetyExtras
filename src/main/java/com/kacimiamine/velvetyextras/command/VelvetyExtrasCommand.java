package com.kacimiamine.velvetyextras.command;

import com.kacimiamine.velvetyextras.VelvetyExtras;
import com.kacimiamine.velvetyextras.util.MessageType;
import com.kacimiamine.velvetyextras.util.MessageUtils;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;

public class VelvetyExtrasCommand {

    private static final Permission reloadPermission = new Permission("velvetyextras.reload", "Reloads VelvetyExtras config", PermissionDefault.OP);

    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("velvetyextras")
                .requires(css -> css.getSender().hasPermission(reloadPermission))
                .then(Commands.literal("reload")
                        .executes(VelvetyExtrasCommand::executeReload))
                .build();
    }

    private static int executeReload(CommandContext<CommandSourceStack> ctx) {
        CommandSender sender = ctx.getSource().getSender();
        sender.sendMessage(MessageUtils.convertToComponent(MessageType.DEFAULT, "Reloading VelvetyExtras config..."));
        VelvetyExtras.instance().reloadVelvetyExtrasConfig(sender);
        return Command.SINGLE_SUCCESS;
    }
}
