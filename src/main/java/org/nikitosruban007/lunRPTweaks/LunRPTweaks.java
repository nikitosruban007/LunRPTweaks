package org.nikitosruban007.lunRPTweaks;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import org.nikitosruban007.lunRPTweaks.commands.*;
import org.nikitosruban007.lunRPTweaks.config.ConfigManager;
import org.nikitosruban007.lunRPTweaks.listener.KnocksListener;
import org.nikitosruban007.lunRPTweaks.util.CooldownManager;

public final class LunRPTweaks extends JavaPlugin {

    @Getter
    private static LunRPTweaks instance;
    @Getter
    private ConfigManager configManager;
    @Getter
    private CooldownManager cooldown;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        this.configManager = new ConfigManager(this);
        this.cooldown = new CooldownManager();

        getServer().getPluginManager().registerEvents(new KnocksListener(this, configManager, cooldown), this);

        getCommand("me").setExecutor(new MeCommand(configManager));
        getCommand("do").setExecutor(new DoCommand(configManager));
        getCommand("roll").setExecutor(new RollCommand(configManager));
        getCommand("try").setExecutor(new TryCommand(configManager));
        getCommand("lrpt").setExecutor(new ReloadConfigCommand(this, configManager));


    }
}
