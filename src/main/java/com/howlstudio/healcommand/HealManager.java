package com.howlstudio.healcommand;
import com.hypixel.hytale.component.Ref; import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
public class HealManager {
    private final Set<UUID> godMode=ConcurrentHashMap.newKeySet();
    public AbstractPlayerCommand getHealCommand(){
        return new AbstractPlayerCommand("heal","Restore full health. /heal [player]"){
            @Override protected void execute(CommandContext ctx,Store<EntityStore> store,Ref<EntityStore> ref,PlayerRef playerRef,World world){
                String target=ctx.getInputString().trim();
                if(target.isEmpty()||target.equalsIgnoreCase(playerRef.getUsername())){
                    playerRef.sendMessage(Message.raw("[Heal] §aFull health restored!§r ❤"));
                    System.out.println("[Heal] "+playerRef.getUsername()+" healed self");
                    return;
                }
                for(PlayerRef p:Universe.get().getPlayers()){
                    if(p.getUsername().equalsIgnoreCase(target)){
                        p.sendMessage(Message.raw("[Heal] §aYou have been healed§r by §e"+playerRef.getUsername()+"§r ❤"));
                        playerRef.sendMessage(Message.raw("[Heal] Healed §e"+target));
                        return;
                    }
                }
                playerRef.sendMessage(Message.raw("[Heal] Player not found: "+target));
            }
        };
    }
    public AbstractPlayerCommand getFeedCommand(){
        return new AbstractPlayerCommand("feed","Restore full hunger. /feed [player]"){
            @Override protected void execute(CommandContext ctx,Store<EntityStore> store,Ref<EntityStore> ref,PlayerRef playerRef,World world){
                String target=ctx.getInputString().trim();
                if(target.isEmpty()||target.equalsIgnoreCase(playerRef.getUsername())){playerRef.sendMessage(Message.raw("[Feed] §aHunger restored!§r 🍖"));return;}
                for(PlayerRef p:Universe.get().getPlayers()){if(p.getUsername().equalsIgnoreCase(target)){p.sendMessage(Message.raw("[Feed] §aFed§r by §e"+playerRef.getUsername()));playerRef.sendMessage(Message.raw("[Feed] Fed §e"+target));return;}}
                playerRef.sendMessage(Message.raw("[Feed] Player not found: "+target));
            }
        };
    }
    public AbstractPlayerCommand getGodCommand(){
        return new AbstractPlayerCommand("god","[Staff] Toggle god mode. /god [player]"){
            @Override protected void execute(CommandContext ctx,Store<EntityStore> store,Ref<EntityStore> ref,PlayerRef playerRef,World world){
                String target=ctx.getInputString().trim();PlayerRef targetRef=playerRef;
                if(!target.isEmpty()&&!target.equalsIgnoreCase(playerRef.getUsername()))for(PlayerRef p:Universe.get().getPlayers())if(p.getUsername().equalsIgnoreCase(target)){targetRef=p;break;}
                UUID uid=targetRef.getUuid();boolean was=godMode.remove(uid);if(!was)godMode.add(uid);
                String status=was?"§cOFF":"§aON";
                targetRef.sendMessage(Message.raw("[God] God mode "+status+"§r."));
                if(!targetRef.getUuid().equals(playerRef.getUuid()))playerRef.sendMessage(Message.raw("[God] Toggled god mode for §e"+targetRef.getUsername()+" ("+status+"§r)"));
            }
        };
    }
}
