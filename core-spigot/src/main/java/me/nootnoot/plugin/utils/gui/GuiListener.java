package me.nootnoot.plugin.utils.gui;

import me.nootnoot.plugin.*;
import me.nootnoot.plugin.registry.*;
import org.bukkit.entity.*;
import org.bukkit.event.*;
import org.bukkit.event.inventory.*;
import org.bukkit.event.player.*;

@Registry(type = RegistryType.LISTENER)
public class GuiListener implements Listener {

    @EventHandler
    public void dragEvent(InventoryDragEvent e){
        if(PluginBootstrap.getInstance().getGuiManager().isInInterface((Player)e.getWhoClicked())){
            if(PluginBootstrap.getInstance().getGuiManager().getCurrentMenu((Player)e.getWhoClicked()).isCancelClick()) {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void select(InventoryClickEvent e){
        if(!(e.getWhoClicked() instanceof Player p)) return;
        if(!(PluginBootstrap.getInstance().getGuiManager().isInInterface(p))) return;
        PluginBootstrap.getInstance().getGuiManager().selectSlot(p, e.getRawSlot(), e);
        if (!(PluginBootstrap.getInstance().getGuiManager().isInInterface((Player) e.getWhoClicked()))) return;
        if(PluginBootstrap.getInstance().getGuiManager().getCurrentMenu((Player)e.getWhoClicked()).isCancelClick()) {
            e.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void exit(InventoryCloseEvent e){
        if(PluginBootstrap.getInstance().getGuiManager().isInInterface((Player)e.getPlayer())){
            MenuInterface menu = PluginBootstrap.getInstance().getGuiManager().getCurrentMenu((Player)e.getPlayer());
            if(menu.getFallBackMenu() != null){
                PluginBootstrap.getInstance().getGuiManager().openInterface((Player)e.getPlayer(), menu.getFallBackMenu());
            }else {
                MenuInterface inter = PluginBootstrap.getInstance().getGuiManager().removeFromMap((Player) e.getPlayer());
                if (inter == null) return;
                if (inter.onClose == null) return;

                inter.onClose.run();
            }
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e){
        if(PluginBootstrap.getInstance().getGuiManager().isInInterface(e.getPlayer())){
            PluginBootstrap.getInstance().getGuiManager().removeFromMap(e.getPlayer());
        }
    }

    @EventHandler
    public void cmd(PlayerCommandPreprocessEvent e){
        if (PluginBootstrap.getInstance().getGuiManager().isInInterface(e.getPlayer())) {
            e.setCancelled(true);
        }
    }
}
