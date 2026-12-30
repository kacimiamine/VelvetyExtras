package com.kacimiamine.velvetyextras.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.kyori.adventure.text.minimessage.MiniMessage;

public class MessageUtils {

    private static final String PREFIX = "<gradient:#00a8e8:#ef476f><i>[VelvetyExtras]</i></gradient> ";

    private static final ComponentLogger LOGGER = ComponentLogger.logger("VelvetyExtras");
    private static final MiniMessage MM = MiniMessage.miniMessage();

    public enum MessageType {
        INFO,
        WARN,
        ERROR,
        SUCCESS,
        DEFAULT
    }

    public static void log(MessageType type, String message) {
        String color = switch (type) {
            case INFO -> "#48cae4";
            case WARN -> "#fdc500";
            case ERROR -> "#ef233c";
            case SUCCESS -> "#16db65";
            case DEFAULT -> "#ffffff";
        };

        Component component = MM.deserialize(PREFIX + "<color:" + color + ">" + message + "</color>");

        switch (type) {
            case INFO, SUCCESS, DEFAULT -> LOGGER.info(component);
            case WARN -> LOGGER.warn(component);
            case ERROR -> LOGGER.error(component);
        }
    }
}
