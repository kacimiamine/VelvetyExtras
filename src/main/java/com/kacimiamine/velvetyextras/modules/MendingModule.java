package com.kacimiamine.velvetyextras.modules;

import com.google.auto.service.AutoService;
import com.kacimiamine.velvetyextras.services.VelvetyModule;
import com.kacimiamine.velvetyextras.services.VelvetyModuleImpl;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Warden;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.VillagerAcquireTradeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.MerchantRecipe;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;

import java.util.List;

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
    private boolean mendingVillagerTradesReplace = false;
    private String mendingVillagerTradesReplaceItem = "BOOKSHELF";
    private int mendingVillagerTradesReplaceItemCount = 1;
    private int mendingVillagerTradesReplaceItemPrice = 3;
    private double mendingDroppedByWardenChance = 0.0D;

    @Override
    protected void loadConfigValues() {
        super.loadConfigValues();
        mendingVillagerTradesEnable = getBoolean("mending.villager-trades.enabled", mendingVillagerTradesEnable);
        mendingVillagerTradesReplace = getBoolean("mending.villager-trades.replace.enabled", mendingVillagerTradesReplace);
        mendingVillagerTradesReplaceItem = getString("mending.villager-trades.replace.item", mendingVillagerTradesReplaceItem).toUpperCase();
        mendingVillagerTradesReplaceItemCount = Math.max(0, getInt("mending.villager-trades.replace.count", mendingVillagerTradesReplaceItemCount));
        mendingVillagerTradesReplaceItemPrice = Math.max(0, getInt("mending.villager-trades.replace.price", mendingVillagerTradesReplaceItemPrice));
        mendingDroppedByWardenChance = getDouble("mending.dropped-by.warden", mendingDroppedByWardenChance);
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onVillagerAcquireTrade(VillagerAcquireTradeEvent event) {
        MerchantRecipe recipe = event.getRecipe();
        ItemStack result = recipe.getResult();
        if (result.getType() != Material.ENCHANTED_BOOK) return;
        EnchantmentStorageMeta meta = (EnchantmentStorageMeta) result.getItemMeta();
        if (meta == null) return;
        if (!meta.hasStoredEnchant(Enchantment.MENDING) || mendingVillagerTradesEnable) return;
        if (!mendingVillagerTradesReplace) {
            event.setCancelled(true);
            return;
        }

        Material replaceItemMaterial = Material.matchMaterial(mendingVillagerTradesReplaceItem);
        if (replaceItemMaterial == null) return;
        ItemStack replaceItem = new ItemStack(replaceItemMaterial, mendingVillagerTradesReplaceItemCount);
        MerchantRecipe newRecipe = new MerchantRecipe(replaceItem, recipe.getUses(), recipe.getMaxUses(),
                recipe.hasExperienceReward(), recipe.getVillagerExperience(), recipe.getPriceMultiplier());
        newRecipe.setIngredients(List.of(new ItemStack(Material.EMERALD, mendingVillagerTradesReplaceItemPrice)));
        event.setRecipe(newRecipe);
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onWardenDeath(EntityDeathEvent event) {
        if (mendingDroppedByWardenChance == 0.0D) return;
        if (!(event.getEntity() instanceof Warden)) return;
        if (mendingDroppedByWardenChance <= Math.random()) return;
        ItemStack mendingBook = new ItemStack(Material.ENCHANTED_BOOK, 1);
        EnchantmentStorageMeta bookMeta = (EnchantmentStorageMeta) mendingBook.getItemMeta();
        bookMeta.addStoredEnchant(Enchantment.MENDING, 1, true);
        mendingBook.setItemMeta(bookMeta);
        event.getDrops().add(mendingBook);
    }
}
