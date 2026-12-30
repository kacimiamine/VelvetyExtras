package com.kacimiamine.velvetyextras.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.kyori.adventure.text.minimessage.MiniMessage;

public class MessageUtils {

    private static final String PREFIX = "<gradient:#00a8e8:#ef476f><i>[VelvetyExtras]</i></gradient> ";

    private static final ComponentLogger LOGGER = ComponentLogger.logger("VelvetyExtras");
    private static final MiniMessage MM = MiniMessage.miniMessage();

    public static Component convertToComponent(MessageType type, String message) {
        String color = switch (type) {
            case INFO -> "#48cae4";
            case WARN -> "#fdc500";
            case ERROR -> "#ef233c";
            case SUCCESS -> "#16db65";
            case DEFAULT -> "#ffffff";
        };

        return MM.deserialize(PREFIX + "<color:" + color + ">" + message + "</color>");
    }

    public static void log(MessageType type, String message) {
        Component component = convertToComponent(type, message);

        switch (type) {
            case INFO, SUCCESS, DEFAULT -> LOGGER.info(component);
            case WARN -> LOGGER.warn(component);
            case ERROR -> LOGGER.error(component);
        }
    }
}
