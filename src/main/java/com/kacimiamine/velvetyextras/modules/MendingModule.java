package com.kacimiamine.velvetyextras.modules;

import com.google.auto.service.AutoService;
import com.kacimiamine.velvetyextras.services.VelvetyModule;
import com.kacimiamine.velvetyextras.services.VelvetyModuleImpl;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.VillagerAcquireTradeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.MerchantRecipe;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;

@AutoService(VelvetyModule.class)
public class MendingModule extends VelvetyModuleImpl {

    @Override
    public String name() {
        return "Mending";
    }

    @Override
    public String configName() {
        return "mending-module.yml";
    }

    // CONFIG
    private boolean mendingVillagerTradesEnable = true;

    @Override
    protected void loadConfigValues() {
        super.loadConfigValues();
        mendingVillagerTradesEnable = getBoolean("mending.villager-trades.enable", mendingVillagerTradesEnable);
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onVillagerAcquireTrade(VillagerAcquireTradeEvent event) {
        MerchantRecipe recipe = event.getRecipe();
        ItemStack result = recipe.getResult();
        if (result.getType() != Material.ENCHANTED_BOOK) return;
        EnchantmentStorageMeta meta = (EnchantmentStorageMeta) result.getItemMeta();
        if (meta == null) return;
        if (!meta.hasStoredEnchant(Enchantment.MENDING) || mendingVillagerTradesEnable) return;
        event.setCancelled(true);
    }
}
