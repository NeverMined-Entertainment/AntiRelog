package ru.leymooo.antirelog.listeners;

import net.ess3.api.events.FlyStatusChangeEvent;
import net.ess3.api.events.teleport.PreTeleportEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;
import ru.leymooo.antirelog.config.Settings;
import ru.leymooo.antirelog.manager.PvPManager;

public class EssentialsListener implements Listener {

    private final PvPManager pvpManager;
    private final Settings settings;

    public EssentialsListener(PvPManager pvpManager, Settings settings) {
        this.pvpManager = pvpManager;
        this.settings = settings;
    }

    @EventHandler
    public void onPreTeleport(PreTeleportEvent event) {
        if (event.getTeleportCause() == PlayerTeleportEvent.TeleportCause.NETHER_PORTAL || event.getTeleportCause() == PlayerTeleportEvent.TeleportCause.END_PORTAL) {
            return;
        }

        if (settings.isDisableTeleportsInPvp() && pvpManager.isInPvP(event.getTeleportee().getBase())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onFlyChange(FlyStatusChangeEvent e) {
        Player affected = e.getAffected().getBase();

        if (affected.getWorld().getName().equals("duel") && !affected.hasPermission("antirelog.bypass")) {
            e.setCancelled(true);
        }
    }
}
