package cn.yuhiy.noBoom;

import org.bukkit.entity.Creeper;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.plugin.java.JavaPlugin;


public final class NoBoom extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("NoBoom 苦力怕防爆炸开启");
    }

    @Override
    public void onDisable() {
    }

    @EventHandler
    public void onBoom (EntityExplodeEvent e) {
        if (e.getEntityType() == EntityType.CREEPER) { e.blockList().clear();}
    }
}
