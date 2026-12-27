package ru.leymooo.antirelog;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SwapPvpPlaceholder extends PlaceholderExpansion {
    @Override
    public @Nullable String onPlaceholderRequest(Player player, @NotNull String params) {
        return Antirelog.enabledPvp.contains(player) ? "§c⚔" : "§a☘";
    }

    @Override
    public @NotNull String getIdentifier() {
        return "antirelog";
    }

    @Override
    public @NotNull String getAuthor() {
        return "none";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0.0";
    }
}
