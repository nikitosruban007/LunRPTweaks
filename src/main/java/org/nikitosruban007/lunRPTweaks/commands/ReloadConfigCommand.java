package org.nikitosruban007.lunRPTweaks.commands;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.nikitosruban007.lunRPTweaks.LunRPTweaks;
import org.nikitosruban007.lunRPTweaks.config.ConfigManager;

public class ReloadConfigCommand implements CommandExecutor {

    private final LunRPTweaks instance;
    private final MiniMessage mini = MiniMessage.miniMessage();
    private final ConfigManager config;

    public ReloadConfigCommand(LunRPTweaks instance, ConfigManager config) {
        this.instance = instance;
        this.config = config;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("lrpt.reload") || (!args[0].equals("reload") && args.length != 1)) return true;

        instance.reloadConfig();

        ((Audience) sender).sendMessage(mini.deserialize(config.reloadConfigFormat()));
        return true;
    }
}
