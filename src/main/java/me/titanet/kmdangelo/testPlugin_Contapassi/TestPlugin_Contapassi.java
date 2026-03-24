package me.titanet.kmdangelo.testPlugin_Contapassi;

import me.titanet.kmdangelo.testPlugin_Contapassi.Classes.User;
import me.titanet.kmdangelo.testPlugin_Contapassi.Listener.CountJumpListener;
import me.titanet.kmdangelo.testPlugin_Contapassi.Listener.CountStepListener;
import me.titanet.kmdangelo.testPlugin_Contapassi.Listener.PlayerJoinAndLeaveListener;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class TestPlugin_Contapassi extends JavaPlugin {

    private Map<UUID, User> userStats = new HashMap<>();

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new PlayerJoinAndLeaveListener(this), this);
        getServer().getPluginManager().registerEvents(new CountStepListener(this), this);
        getServer().getPluginManager().registerEvents(new CountJumpListener(this), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public Map<UUID, User> getUserStats() {
        return userStats;
    }
}
