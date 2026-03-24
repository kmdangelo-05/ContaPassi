package me.titanet.kmdangelo.testPlugin_Contapassi.Classes;

import org.bukkit.Statistic;
import org.bukkit.entity.Player;

import java.util.Objects;

public class User {
    private Player player;

    private int sessionSteps;
    private int sessionJumps;

    public int getTotalPlayerJumps() {
        return totalPlayerJumps;
    }

    public void setTotalPlayerJumps(int totalPlayerJumps) {
        this.totalPlayerJumps = totalPlayerJumps;
    }

    public int getSessionJumps() {
        return sessionJumps;
    }

    public void setSessionJumps(int sessionJumps) {
        this.sessionJumps = sessionJumps;
    }

    private int totalPlayerJumps;

    public void setPlayer(Player player) {
        this.player = player;
    }

    public User(Player player) {
        this.player=player;
        sessionSteps = 0;
        sessionJumps = 0;
        totalPlayerJumps = player.getStatistic(Statistic.JUMP);}

    public int getSalti() {
        return sessionJumps;
    }

    public Player getPlayer() {
        return player;
    }

    public int getSessionSteps() {
        return sessionSteps;
    }

    public void setSessionSteps(int sessionSteps) {
        this.sessionSteps = sessionSteps;
    }

    public void setSalti(int salti) {
        this.sessionJumps = salti;
    }

    public void setUuid(Player player) {
        this.player = player;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof User user)) return false;
        return Objects.equals(player, user.player);
    }

    @Override
    public int hashCode() {
        return Objects.hash(player);
    }

    @Override
    public String toString() {
        return player.getName() + ": {" +
                "passi = " + sessionSteps +
                ", salti = " + sessionJumps +
                '}';
    }
}
