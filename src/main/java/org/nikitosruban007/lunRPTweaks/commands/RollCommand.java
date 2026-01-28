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

public class RollCommand implements CommandExecutor {

    private final ConfigManager config;
    private final Random random = new Random();
    private final MiniMessage mini = MiniMessage.miniMessage();

    public RollCommand(ConfigManager config) {
        this.config = config;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player p)) return true;

        int max = config.rollDefaultMax();
        if (args.length > 0)
            try { max = Integer.parseInt(args[0]); } catch (Exception ignored) {}

        if (max < 1 || max > config.rollMaxLimit()) return true;

        int result = random.nextInt(max) + 1;

        var msg = mini.deserialize(
                config.rollFormat()
                        .replace("%player%", p.getName())
                        .replace("%result%", String.valueOf(result))
                        .replace("%max%", String.valueOf(max))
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