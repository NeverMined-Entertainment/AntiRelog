package ru.leymooo.antirelog.listeners;

import com.comphenix.protocol.PacketType;
import com.destroystokyo.paper.event.player.PlayerElytraBoostEvent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.*;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.*;
import org.bukkit.event.inventory.*;
import org.bukkit.event.player.*;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.event.world.ChunkUnloadEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;
import org.spigotmc.event.entity.EntityMountEvent;
import ru.leymooo.antirelog.Antirelog;
import ru.leymooo.antirelog.config.Messages;
import ru.leymooo.antirelog.config.Settings;
import ru.leymooo.antirelog.manager.PvPManager;
import ru.leymooo.antirelog.util.Utils;
import ru.leymooo.antirelog.util.VersionUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class PvPListener implements Listener {

    private final static String META_KEY = "ar-f-shooter";
    private final static List<String> LITE_BAN_COMMANDS = List.of("ban", "lban", "kick", "lkick", "ipban", "lipban", "banip", "ban-ip", "tempipban", "tempbanip", "iptempban", "tempban", "ltempban", "tban", "tmpban", "checkhack");

    private final Plugin plugin;
    private final PvPManager pvpManager;
    private final Messages messages;
    private final Settings settings;
    private final Map<Player, AtomicInteger> allowedTeleports = new HashMap<>();

    public PvPListener(Plugin plugin, PvPManager pvpManager, Settings settings) {
        this.plugin = plugin;
        this.pvpManager = pvpManager;
        this.settings = settings;
        this.messages = settings.getMessages();
        plugin.getServer().getScheduler().runTaskTimer(plugin, () -> {
            allowedTeleports.values().forEach(ai -> ai.set(ai.get() + 1));
            allowedTeleports.values().removeIf(ai -> ai.get() >= 5);
        }, 1L, 1L);
    }

    /*@EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void onExpBottle(ExpBottleEvent event) {

        if (settings.getExpBottleCooldown() <= 0) return;

        if (event.getEntity().getShooter() == null) return;
        if (!(event.getEntity().getShooter() instanceof Player player)) return;

        player.setCooldown(Material.EXPERIENCE_BOTTLE, settings.getExpBottleCooldown());

    } */

    @EventHandler
    private void onElytra(PlayerMoveEvent event) {

        if (!event.getTo().getWorld().equals(event.getFrom().getWorld())
                || event.getFrom().distance(event.getTo()) < 0.1) return;

        Player player = event.getPlayer();
        if (!settings.isDisableElytra() || !pvpManager.isInPvP(player)) return;

        if (player.isGliding())
            player.setGliding(false);

    }

    @EventHandler
    private void onGlide(EntityToggleGlideEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!settings.isDisableElytra() || !pvpManager.isInPvP(player)) return;
        if (event.isGliding()) event.setCancelled(true);
    }

    @EventHandler
    private void onDrag(InventoryDragEvent event) {

        if (event.getOldCursor().getType() != Material.ELYTRA || event.getRawSlots().isEmpty()) return;
        if (!event.getRawSlots().contains(6)) return;

        Player player = (Player) event.getWhoClicked();
        if (!settings.isDisableElytra() || !pvpManager.isInPvP(player)) return;

        event.setResult(Event.Result.DENY);
        player.sendMessage(settings.getMessages().getElytraDisabled()
                .replace("%time%", pvpManager.getTimeRemainingInPvP(player) + ""));
        event.setCancelled(true);

    }

    @EventHandler
    private void onClick(InventoryClickEvent event) {

        if (event.getClickedInventory() == null
                || event.getClickedInventory().getType() != InventoryType.PLAYER
                || event.getSlot() < 0)
            return;

        Player player = (Player) event.getWhoClicked();
        if (!settings.isDisableElytra() || !pvpManager.isInPvP(player)) return;

        int slot = event.getSlot();
        ClickType type = event.getClick();

        if (slot != 38
                && (type == ClickType.SHIFT_LEFT || type == ClickType.SHIFT_RIGHT)
                && event.getCurrentItem() != null
                && event.getCurrentItem().getType() == Material.ELYTRA
                && event.getClickedInventory().getItem(38) == null) {
            player.sendMessage(settings.getMessages().getElytraDisabled()
                    .replace("%time%", pvpManager.getTimeRemainingInPvP(player) + ""));
            event.setCancelled(true);
            return;
        }

        if (slot != 38) return;

        if ((type == ClickType.LEFT || type == ClickType.RIGHT)
                && event.getCursor() != null
                && event.getCursor().getType() == Material.ELYTRA) {
            player.sendMessage(settings.getMessages().getElytraDisabled()
                    .replace("%time%", pvpManager.getTimeRemainingInPvP(player) + ""));
            event.setCancelled(true);
            return;
        }

        if (type == ClickType.SWAP_OFFHAND
                && event.getClickedInventory().getItem(40) != null
                && event.getClickedInventory().getItem(40).getType() == Material.ELYTRA) {
            player.sendMessage(settings.getMessages().getElytraDisabled()
                    .replace("%time%", pvpManager.getTimeRemainingInPvP(player) + ""));
            event.setCancelled(true);
            return;
        }

        if (type == ClickType.NUMBER_KEY
                && event.getClickedInventory().getItem(event.getHotbarButton()) != null
                && event.getClickedInventory().getItem(event.getHotbarButton()).getType() == Material.ELYTRA) {
            player.sendMessage(settings.getMessages().getElytraDisabled()
                    .replace("%time%", pvpManager.getTimeRemainingInPvP(player) + ""));
            event.setCancelled(true);
            return;
        }

    }

    @EventHandler
    private void onInteractElytra(PlayerInteractEvent event) {

        if (event.useItemInHand().equals(Event.Result.DENY)
                || event.getAction() == Action.PHYSICAL) return;

        Player player = event.getPlayer();
        if (!settings.isDisableElytra() || !pvpManager.isInPvP(player)) return;

        ItemStack current = event.getPlayer().getInventory().getChestplate();
        if (current != null && current.getType() != Material.AIR) return;

        if (event.getItem() != null && event.getItem().getType() == Material.ELYTRA) {
            player.sendMessage(settings.getMessages().getElytraDisabled()
                    .replace("%time%", pvpManager.getTimeRemainingInPvP(player) + ""));
            event.setCancelled(true);
        }

    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void onPlace(BlockPlaceEvent event) {
        if (event.getBlockPlaced().getType() != Material.COBWEB) return;
        if (settings.isDisableCobweb() && pvpManager.isInPvP(event.getPlayer()))
            event.setCancelled(true);
    }

    @EventHandler
    private void onExpBottle(PlayerInteractEvent event) {

        if (settings.getExpBottleCooldown() <= 0 || !pvpManager.isInPvP(event.getPlayer())) return;
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.RIGHT_CLICK_AIR) return;
        if (event.getItem() == null || event.getItem().getType() != Material.EXPERIENCE_BOTTLE) return;

        if (event.getPlayer().getCooldown(Material.EXPERIENCE_BOTTLE) > 0) {
            event.setCancelled(true);
            return;
        }

        plugin.getServer().getScheduler().runTask(plugin, () -> {
            event.getPlayer().setCooldown(Material.EXPERIENCE_BOTTLE, settings.getExpBottleCooldown());
        });

    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    private void onInteract(PlayerInteractEvent event) {

        if (event.getClickedBlock() == null || event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (event.getClickedBlock().getType() != Material.ENDER_CHEST) return;

        Player player = event.getPlayer();
        if (settings.isOpenEnderChest() || !this.pvpManager.isInPvP(player)) return;

        event.setCancelled(true);
        player.sendMessage(settings.getMessages().getEnderChestCantOpen()
                .replace("%time%", pvpManager.getTimeRemainingInPvP(player) + ""));

    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    private void onEnderChestOpen(InventoryOpenEvent event) {

        if (event.getInventory().getType() != InventoryType.ENDER_CHEST) return;

        if (!(event.getPlayer() instanceof Player player)) return;

        if (settings.isOpenEnderChest() || !this.pvpManager.isInPvP(player)) return;

        event.setCancelled(true);
        player.sendMessage(settings.getMessages().getEnderChestCantOpen()
                .replace("%time%", pvpManager.getTimeRemainingInPvP(player) + ""));

    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onDamageByEntity(EntityDamageByEntityEvent event) {
        if (event.getEntity().getType() != EntityType.PLAYER) {
            return;
        }

        Player target = (Player) event.getEntity();
        Player damager = getDamager(event.getDamager());

        if (damager != null) {
            if (this.settings.isSwapPvpMode()) {
                if (!Antirelog.enabledPvp.contains(damager)) {
                    damager.sendMessage("§cУ вас выключен PVP-режим!");
                    event.setCancelled(true);
                    return;
                }

                if (!Antirelog.enabledPvp.contains(target)) {
                    damager.sendMessage("§cДанный игрок отключил PVP-режим!");
                    event.setCancelled(true);
                    return;
                }
            }
        }

        pvpManager.playerDamagedByPlayer(damager, target);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onInteractWithEntity(PlayerInteractEntityEvent event) {
        if (settings.isCancelInteractWithEntities() && pvpManager.isPvPModeEnabled() && pvpManager.isInPvP(event.getPlayer())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onCombust(EntityCombustByEntityEvent event) {
        if (!(event.getEntity() instanceof Player))
            return;
        Player target = (Player) event.getEntity();
        Player damager = getDamager(event.getCombuster());
        pvpManager.playerDamagedByPlayer(damager, target);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onShootBow(EntityShootBowEvent event) {
        if (VersionUtils.isVersion(14) && event.getProjectile() instanceof Firework && event.getEntity().getType() == EntityType.PLAYER) {
            event.getProjectile().setMetadata(META_KEY, new FixedMetadataValue(plugin, event.getEntity().getUniqueId()));
        }
    }


    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPotionSplash(PotionSplashEvent e) {
        if (e.getPotion() != null && e.getPotion().getShooter() instanceof Player) {
            Player shooter = (Player) e.getPotion().getShooter();
            for (LivingEntity en : e.getAffectedEntities()) {
                if (en.getType() == EntityType.PLAYER && en != shooter) {
                    for (PotionEffect ef : e.getPotion().getEffects()) {
                        if (ef.getType().equals(PotionEffectType.POISON)) {
                            pvpManager.playerDamagedByPlayer(shooter, (Player) en);
                        }
                    }
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent ev) {
        if (ev.getCause() == TeleportCause.NETHER_PORTAL || ev.getCause() == TeleportCause.END_PORTAL) {
            return;
        }

        if (settings.isDisableTeleportsInPvp() && pvpManager.isInPvP(ev.getPlayer())) {
            if (allowedTeleports.containsKey(ev.getPlayer())) { //allow all teleport in 4-5 ticks after chorus or ender pearl
                return;
            }

            if ((VersionUtils.isVersion(9) && ev.getCause() == TeleportCause.CHORUS_FRUIT) || ev.getCause() == TeleportCause.ENDER_PEARL) {
                allowedTeleports.put(ev.getPlayer(), new AtomicInteger(0));
                return;
            }
            if (ev.getFrom().getWorld() != ev.getTo().getWorld()) {
                ev.setCancelled(true);
                return;
            }
            if (ev.getFrom().distanceSquared(ev.getTo()) > 100) { //10 = 10 blocks
                ev.setCancelled(true);
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onCommand(PlayerCommandPreprocessEvent e) {
        String pCommand = e.getMessage().substring(1);

        pCommand = pCommand.replaceAll("-[a-zA-Z0-9]\u0020", "");

        String[] args = pCommand.split("\u0020");

        if (args.length >= 2) {
            if (LITE_BAN_COMMANDS.contains(args[0].toLowerCase())) {
                if (pvpManager.isInPvP(Bukkit.getPlayer(args[1])) && !e.getPlayer().hasPermission("antirelog.skam")) {
                    e.getPlayer().sendMessage("§cВы не можете этого сделать, так как данный игрок в кт!");

                    e.setCancelled(true);

                    return;
                }
            }
        }

        if (settings.isDisableCommandsInPvp() && pvpManager.isInPvP(e.getPlayer())) {

            String command = e.getMessage().split(" ")[0].replaceFirst("/", "");
            if (pvpManager.isCommandWhiteListed(command)) {
                return;
            }
            e.setCancelled(true);

            String message = Utils.color(messages.getCommandsDisabled());
            if (!message.isEmpty()) {
                int time = pvpManager.getTimeRemainingInDuelsPvp(e.getPlayer());
                if (time > 0) e.getPlayer().sendMessage(Utils.replaceTime(message, time));
                else
                    e.getPlayer().sendMessage(Utils.replaceTime(message, pvpManager.getTimeRemainingInPvP(e.getPlayer())));
            }

        }
    }


    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onKick(PlayerKickEvent e) {
        Player player = e.getPlayer();

        if (pvpManager.isInSilentPvP(player)) {
            pvpManager.stopPvPSilent(player);
            return;
        }

        if (!pvpManager.isInPvP(player)) {
            return;
        }

        pvpManager.stopPvPSilent(player);

        if (settings.getKickMessages().isEmpty()) {
            kickedInPvp(player);
            return;
        }
        if (e.getReason() == null) {
            return;
        }
        String reason = ChatColor.stripColor(e.getReason().toLowerCase());
        for (String killReason : settings.getKickMessages()) {
            if (reason.contains(killReason.toLowerCase())) {
                kickedInPvp(player);
                return;
            }
        }
    }

    private void kickedInPvp(Player player) {
        if (settings.isKillOnKick() && Antirelog.getAveragePing() < 500) {
            player.setHealth(0);
            sendLeavedInPvpMessage(player);
        }
        if (settings.isRunCommandsOnKick()) {
            runCommands(player);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onQuit(PlayerQuitEvent e) {
        allowedTeleports.remove(e.getPlayer());
        if (settings.isHideLeaveMessage()) {
            e.setQuitMessage(null);
        }
        if (pvpManager.isInPvP(e.getPlayer())) {
            pvpManager.stopPvPSilent(e.getPlayer());
            if (settings.isKillOnLeave() && Antirelog.getAveragePing() < 500) {
                sendLeavedInPvpMessage(e.getPlayer());
                e.getPlayer().setHealth(0);
            } else {
                pvpManager.stopPvPSilent(e.getPlayer());
            }
            runCommands(e.getPlayer());
        }
        if (pvpManager.isInSilentPvP(e.getPlayer())) {
            pvpManager.stopPvPSilent(e.getPlayer());
        }

        // Infinity PVP
        // pvpManager.stopInfinityPvp(e.getPlayer());

    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDeath(PlayerDeathEvent e) {
        if (settings.isHideDeathMessage()) {
            e.setDeathMessage(null);
        }
        if (pvpManager.isInSilentPvP(e.getEntity()) || pvpManager.isInPvP(e.getEntity())) {
            pvpManager.stopPvPSilent(e.getEntity());
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onJoin(PlayerJoinEvent e) {
        if (settings.isHideJoinMessage()) {
            e.setJoinMessage(null);
        }
    }

    private void sendLeavedInPvpMessage(Player p) {
        String message = Utils.color(messages.getPvpLeaved()).replace("%player%", p.getName());
        if (!message.isEmpty()) {
            for (Player pl : Bukkit.getOnlinePlayers()) {
                pl.sendMessage(message);
            }
        }
    }

    private void runCommands(Player leaved) {
        if (!settings.getCommandsOnLeave().isEmpty()) {
            settings.getCommandsOnLeave().forEach(command -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(),
                    Utils.color(command).replace("%player%", leaved.getName())));
        }
    }

    private Player getDamager(Entity damager) {
        if (damager instanceof Player) {
            return (Player) damager;
        } else if (damager instanceof Projectile) {
            Projectile proj = (Projectile) damager;
            if (proj.getShooter() instanceof Player) {
                return (Player) proj.getShooter();
            }
        } else if (damager instanceof TNTPrimed) {
            TNTPrimed tntPrimed = (TNTPrimed) damager;
            return getDamager(tntPrimed.getSource());
        } else if (VersionUtils.isVersion(9) && damager instanceof AreaEffectCloud) {
            AreaEffectCloud aec = (AreaEffectCloud) damager;
            if (aec.getSource() instanceof Player) {
                return (Player) aec.getSource();
            }
        } else if (VersionUtils.isVersion(14) && damager instanceof Firework) {
            if (damager.hasMetadata(META_KEY)) {
                MetadataValue metadata = null;
                for (MetadataValue metadataValue : damager.getMetadata(META_KEY)) {
                    if (metadataValue.getOwningPlugin() == plugin) {
                        metadata = metadataValue;
                        break;
                    }
                }
                if (metadata != null) {
                    damager.removeMetadata(META_KEY, plugin);
                    return Bukkit.getPlayer((UUID) metadata.value());
                }
            }
        }
        return null;
    }


    @EventHandler
    public void onMountEvent(EntityMountEvent e) {
        if (!settings.isDisableMountInPvp() || !(e.getEntity() instanceof Player)) {
            return;
        }

        Player player = (Player) e.getEntity();

        if (this.pvpManager.isInPvP(player)) {
            player.sendMessage(settings.getMessages().getItemDisabledInPvp());
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onUnloadChunk(ChunkUnloadEvent e) {
        if (!this.settings.isDisablePearlBug()) {
            return;
        }

        for (Entity entity : e.getChunk().getEntities()) {
            if (entity.getType() == EntityType.ENDER_PEARL) {
                entity.remove();
            }
        }
    }

    @EventHandler
    public void onThrowEvent(ProjectileLaunchEvent e) {
        if (!this.settings.isDisablePearlBug()) {
            return;
        }

        if (e.getEntity().getType() != EntityType.ENDER_PEARL) {
            return;
        }

        Bukkit.getScheduler().runTaskLater(this.plugin, () -> {
            if (e.getEntity().isValid()) {
                e.getEntity().remove();
            }
        }, 20 * 10);
    }

    @EventHandler
    public void onQuitEvent(PlayerQuitEvent e) {
        Antirelog.enabledPvp.remove(e.getPlayer());
    }

}
