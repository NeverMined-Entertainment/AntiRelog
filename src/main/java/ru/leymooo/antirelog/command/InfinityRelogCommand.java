package ru.leymooo.antirelog.command;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import ru.leymooo.antirelog.manager.PvPManager;

public class InfinityRelogCommand implements CommandExecutor {

    private final PvPManager pvpManager;

    public InfinityRelogCommand(PvPManager pvpManager) {
        this.pvpManager = pvpManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!sender.hasPermission("antirelog.admin")) return true;

        if (args.length == 0) {
            sender.sendMessage("/infinity-relog <Игрок> [true/false]");
            return true;
        }

        Player player = Bukkit.getPlayer(args[0]);
        if (player == null || !player.isOnline() || player.isDead()) {
            sender.sendMessage("Игрок оффлайн или мёртв");
            return true;
        }

        if (args.length == 1) {
            if (pvpManager.isInInfinityPvp(player)) {
                pvpManager.stopInfinityPvp(player);
            } else {
                pvpManager.stopInfinityPvp(player);
            }
            return true;
        }

        if (Boolean.parseBoolean(args[1])) {
            pvpManager.startInfinityPvp(player);
        } else {
            pvpManager.stopInfinityPvp(player);
        }

        return true;

    }

}
