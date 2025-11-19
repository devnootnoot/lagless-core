package me.nootnoot.plugin.utils;

import org.bukkit.*;
import org.bukkit.enchantments.*;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.*;
import org.bukkit.persistence.*;

import java.util.*;

public class ItemBuilder {
    private final ItemStack item;
    private final ItemMeta meta;

    public ItemBuilder(Material material) {
        this.item = new ItemStack(material);
        this.meta = item.getItemMeta();
    }

    public ItemBuilder(ItemStack item) {
        this.item = item.clone();
        this.meta = this.item.getItemMeta();
    }

    public static ItemBuilder of(Material material) {
        return new ItemBuilder(material);
    }

    public static ItemBuilder of(ItemStack item) {
        return new ItemBuilder(item);
    }

    public ItemBuilder amount(int amount) {
        item.setAmount(amount);
        return this;
    }

    public ItemBuilder name(String name) {
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));
        return this;
    }

    public ItemBuilder lore(List<String> lines) {
        List<String> colored = new ArrayList<>();
        for (String line : lines) colored.add(ChatColor.translateAlternateColorCodes('&', line));
        meta.setLore(colored);
        return this;
    }

    public ItemBuilder lore(String... lines) {
        List<String> list = new ArrayList<>();
        for (String s : lines) list.add(ChatColor.translateAlternateColorCodes('&', s));
        meta.setLore(list);
        return this;
    }

    public ItemBuilder addLore(String... lines) {
        List<String> lore = meta.hasLore() ? new ArrayList<>(meta.getLore()) : new ArrayList<>();
        for (String s : lines) lore.add(ChatColor.translateAlternateColorCodes('&', s));
        meta.setLore(lore);
        return this;
    }

    public ItemBuilder enchant(Enchantment ench, int level) {
        meta.addEnchant(ench, level, true);
        return this;
    }

    public ItemBuilder enchants(Map<Enchantment, Integer> map) {
        map.forEach((e, lvl) -> meta.addEnchant(e, lvl, true));
        return this;
    }

    public ItemBuilder flag(ItemFlag flag) {
        meta.addItemFlags(flag);
        return this;
    }

    public ItemBuilder flags(ItemFlag... flags) {
        meta.addItemFlags(flags);
        return this;
    }

    public ItemBuilder unbreakable(boolean value) {
        meta.setUnbreakable(value);
        return this;
    }

    public ItemBuilder model(int data) {
        meta.setCustomModelData(data);
        return this;
    }

    public <T, Z> ItemBuilder pdc(NamespacedKey key, PersistentDataType<T, Z> type, Z value) {
        meta.getPersistentDataContainer().set(key, type, value);
        return this;
    }

    public <T, Z> Z getPdc(NamespacedKey key, PersistentDataType<T, Z> type) {
        return meta.getPersistentDataContainer().get(key, type);
    }

    public ItemBuilder glow() {
        meta.addEnchant(Enchantment.LUCK, 1, true);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        return this;
    }

    public PersistentDataContainer pdc() {
        return meta.getPersistentDataContainer();
    }

    public ItemStack build() {
        item.setItemMeta(meta);
        return item;
    }

    public ItemBuilder meta(java.util.function.Consumer<ItemMeta> consumer) {
        consumer.accept(meta);
        return this;
    }

    public ItemBuilder cloneBuilder() {
        return new ItemBuilder(build().clone());
    }
}
