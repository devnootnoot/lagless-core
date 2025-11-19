package me.nootnoot.plugin.utils.gui;

import lombok.*;
import org.bukkit.entity.*;
import org.bukkit.event.inventory.*;

import java.util.*;

public class GuiManager {
    @Getter
    private final HashMap<Player, MenuInterface> playersInMenu = new HashMap<>();

    public boolean isInInterface(Player p){
        return playersInMenu.containsKey(p);
    }
    public MenuInterface getCurrentMenu(Player p){
        for(Player player : playersInMenu.keySet()){
            if(player == p){
                return playersInMenu.get(p);
            }
        }
        return null;
    }

    public void openInterface(Player p, MenuInterface menu){
        if(isInInterface(p)){
            removeFromMap(p);
        }
        menu.setOwner(p);
        menu.define();
        menu.inventory = menu.loadInventory();
        p.openInventory(menu.inventory);
        playersInMenu.put(p, menu);
    }

    public boolean closeInterface(Player p){
        if(isInInterface(p)){
            p.closeInventory();
            playersInMenu.remove(p);
            return true;
        }
        return false;
    }

    public void clear(){
        playersInMenu.clear();
    }

    public MenuInterface removeFromMap(Player p){
        return playersInMenu.remove(p);
    }

    public void selectSlot(Player p, int slot, InventoryClickEvent e){
        playersInMenu.get(p).setE(e);
        playersInMenu.get(p).chooseIndex(slot);
    }
}
