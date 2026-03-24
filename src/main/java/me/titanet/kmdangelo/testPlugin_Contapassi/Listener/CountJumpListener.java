package me.titanet.kmdangelo.testPlugin_Contapassi.Listener;

import me.titanet.kmdangelo.testPlugin_Contapassi.Classes.User;
import me.titanet.kmdangelo.testPlugin_Contapassi.TestPlugin_Contapassi;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Statistic;
import org.bukkit.Tag;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerStatisticIncrementEvent;

import java.net.http.WebSocket;

public class CountJumpListener implements Listener {
    TestPlugin_Contapassi plugin;

    public CountJumpListener(TestPlugin_Contapassi plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJumpEvent(PlayerMoveEvent e) {
        Location underBlock = e.getFrom().clone().subtract(0,0.1,0);
        Material underBlockMaterial = underBlock.getBlock().getType();
        User user = plugin.getUserStats().get(e.getPlayer().getUniqueId());

        if (e.getFrom().getBlock().getLocation().getY() == e.getTo().getBlock().getLocation().getY()) return;
        else if (e.getPlayer().isFlying()) return;
        else if (e.getPlayer().isClimbing()) return;
        else if (e.getPlayer().isSwimming()) return;
        else if (Tag.STAIRS.isTagged(underBlockMaterial) || Tag.SLABS.isTagged(underBlockMaterial)) return;
        else if (e.getFrom().getBlock().getLocation().getY() < e.getTo().getBlock().getLocation().getY()) {
            user.setSalti(user.getSalti() + 1);
            e.getPlayer().sendMessage("Fin ora hai saltato " + user.getSalti() +" volte!");
        }
        else return;
    }

}
