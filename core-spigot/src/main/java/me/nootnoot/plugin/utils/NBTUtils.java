package me.nootnoot.plugin.utils;

import net.minecraft.nbt.*;
import org.bukkit.craftbukkit.v1_20_R1.inventory.*;
import org.bukkit.inventory.*;

public class NBTUtils {
    public static CompoundTag getTag(ItemStack item) {
        net.minecraft.world.item.ItemStack nms = CraftItemStack.asNMSCopy(item);
        return nms.hasTag() ? nms.getTag() : new CompoundTag();
    }

    public static ItemStack setTag(ItemStack item, CompoundTag tag) {
        net.minecraft.world.item.ItemStack nms = CraftItemStack.asNMSCopy(item);
        nms.setTag(tag);
        return CraftItemStack.asBukkitCopy(nms);
    }

    public static boolean hasKey(ItemStack item, String key) {
        return getTag(item).contains(key);
    }

    public static ItemStack removeKey(ItemStack item, String key) {
        CompoundTag tag = getTag(item);
        tag.remove(key);
        return setTag(item, tag);
    }

    public static ItemStack setString(ItemStack item, String key, String value) {
        CompoundTag tag = getTag(item);
        tag.putString(key, value);
        return setTag(item, tag);
    }

    public static String getString(ItemStack item, String key) {
        CompoundTag tag = getTag(item);
        return tag.contains(key) ? tag.getString(key) : null;
    }

    public static ItemStack setInt(ItemStack item, String key, int value) {
        CompoundTag tag = getTag(item);
        tag.putInt(key, value);
        return setTag(item, tag);
    }

    public static int getInt(ItemStack item, String key) {
        CompoundTag tag = getTag(item);
        return tag.contains(key) ? tag.getInt(key) : 0;
    }

    public static ItemStack setBoolean(ItemStack item, String key, boolean value) {
        CompoundTag tag = getTag(item);
        tag.putBoolean(key, value);
        return setTag(item, tag);
    }

    public static boolean getBoolean(ItemStack item, String key) {
        CompoundTag tag = getTag(item);
        return tag.contains(key) && tag.getBoolean(key);
    }

    public static CompoundTag getCompound(ItemStack item, String key) {
        CompoundTag tag = getTag(item);
        return tag.contains(key, Tag.TAG_COMPOUND) ? tag.getCompound(key) : new CompoundTag();
    }

    public static ItemStack setCompound(ItemStack item, String key, CompoundTag value) {
        CompoundTag tag = getTag(item);
        tag.put(key, value);
        return setTag(item, tag);
    }

    public static String toString(ItemStack item) {
        return getTag(item).toString();
    }

    public static ItemStack apply(ItemStack item, java.util.function.Consumer<CompoundTag> consumer) {
        CompoundTag tag = getTag(item);
        consumer.accept(tag);
        return setTag(item, tag);
    }

    public static ItemStack cloneNBT(ItemStack item) {
        return setTag(item.clone(), getTag(item).copy());
    }
}
