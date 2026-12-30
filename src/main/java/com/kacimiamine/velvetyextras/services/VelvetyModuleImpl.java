package com.kacimiamine.velvetyextras.services;

import com.google.auto.service.AutoService;
import com.kacimiamine.velvetyextras.util.MessageType;
import com.kacimiamine.velvetyextras.util.MessageUtils;

@AutoService(VelvetyModule.class)
public class VelvetyModuleImpl implements VelvetyModule {

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public void enable() {
        MessageUtils.log(MessageType.SUCCESS, "Module implementation is enabled");
    }

    @Override
    public void disable() {
        MessageUtils.log(MessageType.SUCCESS, "Module implementation is disabled");
    }
}
