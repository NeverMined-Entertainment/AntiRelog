package ru.leymooo.antirelog.listeners;

import me.realized.duels.api.event.request.RequestAcceptEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import ru.leymooo.antirelog.manager.PvPManager;

public class DuelListener implements Listener {

    private final PvPManager pvpManager;

    public DuelListener(PvPManager pvpManager) {
        this.pvpManager = pvpManager;
    }

    @EventHandler
    public void onRequestAcceptDuel(RequestAcceptEvent e) {
        if (pvpManager.isInPvP(e.getSource()) || pvpManager.isInPvP(e.getTarget())) {
            e.setCancelled(true);
        }
    }

}
