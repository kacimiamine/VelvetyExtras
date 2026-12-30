package com.kacimiamine.velvetyextras.modules;

import com.google.auto.service.AutoService;
import com.kacimiamine.velvetyextras.services.VelvetyModule;
import com.kacimiamine.velvetyextras.services.VelvetyModuleImpl;
import io.papermc.paper.event.block.VaultChangeStateEvent;
import org.bukkit.block.Vault;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;

@AutoService(VelvetyModule.class)
public class TrialChamberVaultModule extends VelvetyModuleImpl {

    @Override
    public String name() {
        return "Trial Chamber Vault";
    }

    @Override
    public String configName() {
        return "trial-chamber-vault-module.yml";
    }

    // CONFIG
    private boolean vaultCanAlwaysBeOpened = false;

    @Override
    protected void loadConfigValues() {
        super.loadConfigValues();
        vaultCanAlwaysBeOpened = getBoolean("vault.can-always-be-opened", vaultCanAlwaysBeOpened);
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onVaultInteract(VaultChangeStateEvent event) {
        if (!vaultCanAlwaysBeOpened) return;
        if (!(event.getBlock().getState() instanceof Vault vault)) return;
        vault.getRewardedPlayers().forEach(vault::removeRewardedPlayer);
        vault.update();
    }
}
