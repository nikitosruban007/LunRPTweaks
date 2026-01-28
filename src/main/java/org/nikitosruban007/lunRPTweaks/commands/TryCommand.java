package org.nikitosruban007.lunRPTweaks.commands;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.nikitosruban007.lunRPTweaks.config.ConfigManager;

import java.util.Random;

public class TryCommand implements CommandExecutor {

    private final ConfigManager config;
    private final Random random = new Random();
    private final MiniMessage mini = MiniMessage.miniMessage();

    public TryCommand(ConfigManager config) {
        this.config = config;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player p) || args.length == 0) return true;

        boolean success = random.nextBoolean();

        String text = String.join(" ", args);
        if (text.length() > config.rpMaxMessageLength())
            text = text.substring(0, config.rpMaxMessageLength());

        String format = success ? config.trySuccessFormat() : config.tryFailFormat();

        var msg = mini.deserialize(
                format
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