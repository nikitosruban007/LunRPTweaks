package org.nikitosruban007.lunRPTweaks.commands;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.nikitosruban007.lunRPTweaks.config.ConfigManager;

import java.util.List;

public class MeCommand implements CommandExecutor {
    private final ConfigManager config;
    private final MiniMessage mini = MiniMessage.miniMessage();

    public MeCommand(ConfigManager config) {
        this.config = config;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player p) || args.length == 0) return true;

        String text = String.join(" ", args);
        if (text.length() > config.rpMaxMessageLength())
            text = text.substring(0, config.rpMaxMessageLength());

        var msg = mini.deserialize(
                config.meFormat()
                        .replace("%player%", p.getName())
                        .replace("%text%", text)
        );

        broadcast(p, msg);
        return true;
    }

    private void broadcast(Player p, net.kyori.adventure.text.Component c) {
        double r2 = config.rpRadius() * config.rpRadius();
        Location l = p.getLocation();
        for (Player pr : p.getWorld().getPlayers())
            if (pr.getLocation().distanceSquared(l) <= r2)
                ((Audience) pr).sendMessage(c);
    }
}
