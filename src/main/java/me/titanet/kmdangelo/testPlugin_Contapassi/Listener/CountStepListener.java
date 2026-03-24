package me.titanet.kmdangelo.testPlugin_Contapassi.Listener;

import me.titanet.kmdangelo.testPlugin_Contapassi.Classes.User;
import me.titanet.kmdangelo.testPlugin_Contapassi.TestPlugin_Contapassi;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.UUID;

public class CountStepListener implements Listener {

    private final TestPlugin_Contapassi plugin;

    public CountStepListener(TestPlugin_Contapassi plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onMovePlayerEvent(PlayerMoveEvent e) {
        UUID playerUUID = e.getPlayer().getUniqueId();
        User user = plugin.getUserStats().get(e.getPlayer().getUniqueId());
        int playerSteps = plugin.getUserStats().get(e.getPlayer().getUniqueId()).getSessionSteps();
        if (!e.getFrom().getBlock().getLocation().equals(e.getTo().getBlock().getLocation())) {
            if(!(e.getFrom().getBlock().getLocation().getX()== (e.getTo().getBlock().getLocation().getX())) || (e.getFrom().getBlock().getLocation().getY() == (e.getTo().getBlock().getLocation().getY()))){
                if(plugin.getUserStats().containsKey(e.getPlayer().getUniqueId())) {
                    user.setSessionSteps(playerSteps + 1);
                    plugin.getUserStats().get(playerUUID).setSessionSteps(playerSteps+1);
                    e.getPlayer().sendMessage("Fin ora hai fatto " + user.getSessionSteps() +" passi!");
                }
            }
        }

    }

}
