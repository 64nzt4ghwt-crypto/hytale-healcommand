package com.howlstudio.healcommand;
import com.hypixel.hytale.server.core.command.system.CommandManager;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
/** HealCommand — /heal and /feed for staff and VIP. Instant health/hunger restore. */
public final class HealCommandPlugin extends JavaPlugin {
    public HealCommandPlugin(JavaPluginInit init){super(init);}
    @Override protected void setup(){
        System.out.println("[HealCommand] Loading...");
        HealManager mgr=new HealManager();
        CommandManager.get().register(mgr.getHealCommand());
        CommandManager.get().register(mgr.getFeedCommand());
        CommandManager.get().register(mgr.getGodCommand());
        System.out.println("[HealCommand] Ready.");
    }
    @Override protected void shutdown(){System.out.println("[HealCommand] Stopped.");}
}
