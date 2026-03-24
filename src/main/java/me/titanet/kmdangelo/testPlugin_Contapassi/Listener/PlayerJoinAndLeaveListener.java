package me.titanet.kmdangelo.testPlugin_Contapassi.Listener;

import me.titanet.kmdangelo.testPlugin_Contapassi.Classes.User;
import me.titanet.kmdangelo.testPlugin_Contapassi.TestPlugin_Contapassi;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerJoinAndLeaveListener implements Listener {

    TestPlugin_Contapassi plugin;

    public PlayerJoinAndLeaveListener(TestPlugin_Contapassi plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoinEvent (PlayerJoinEvent e) {
        e.setJoinMessage("&3&lBenvenuto nel server test!");
        plugin.getUserStats().putIfAbsent(e.getPlayer().getUniqueId(), new User(e.getPlayer()));
    }

    @EventHandler
    public void onPlayerLeaveEvent (PlayerQuitEvent e) {
        plugin.getUserStats().remove(e.getPlayer().getUniqueId());
    }

}
