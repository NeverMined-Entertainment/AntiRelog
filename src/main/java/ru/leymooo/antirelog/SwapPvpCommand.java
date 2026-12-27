package ru.leymooo.antirelog;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class SwapPvpCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (commandSender instanceof Player) {
            this.onCommand((Player) commandSender);
        }
        return true;
    }

    private void onCommand(Player player) {
        if (Antirelog.enabledPvp.contains(player)) {
            Antirelog.enabledPvp.remove(player);
            player.sendMessage("§cВы выключили PVP-режим!");
        } else {
            Antirelog.enabledPvp.add(player);
            player.sendMessage("§aВы включили PVP-режим!");
        }
    }
}
