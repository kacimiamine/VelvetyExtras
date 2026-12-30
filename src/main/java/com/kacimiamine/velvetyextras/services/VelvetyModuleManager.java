package com.kacimiamine.velvetyextras.services;

import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;

public class VelvetyModuleManager {

    private static final List<VelvetyModule> modules = new ArrayList<>();

    public static void loadModules(ClassLoader loader) {
        ServiceLoader.load(VelvetyModule.class, loader).forEach(module -> {
                module.enable();
                if (module.isEnabled()) modules.add(module);
        });
    }

    public static void unloadModules() {
        modules.forEach(VelvetyModule::disable);
        modules.clear();
    }
}
