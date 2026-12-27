package ru.leymooo.antirelog.event.duel;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

public class DuelPvpStoppedEvent extends Event {

    private static final HandlerList handlers = new HandlerList();

    private final Player player;
    private final boolean force;

    public DuelPvpStoppedEvent(Player player, boolean force) {
        this.player = player;
        this.force = force;
    }

    public Player getPlayer() {
        return player;
    }

    public boolean isForce() {
        return force;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

}
