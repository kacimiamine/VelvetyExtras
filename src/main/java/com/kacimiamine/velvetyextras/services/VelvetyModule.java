package com.kacimiamine.velvetyextras.services;

public interface VelvetyModule {

    /**
     * Check if this module is enabled.
     * @return true if enabled
     */
    boolean isEnabled();

    /**
     * Enable this module.
     */
    void enable();

    /**
     * Disable this module.
     */
    void disable();

    /**
     * Get the module name
     * @return The module name
     */
    String name();

    /**
     * Get the module's config file name
     * @return The config file name
     */
    String configName();
}
