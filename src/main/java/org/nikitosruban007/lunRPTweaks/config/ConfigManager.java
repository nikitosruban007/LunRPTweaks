package org.nikitosruban007.lunRPTweaks.config;

import org.bukkit.Sound;
import org.nikitosruban007.lunRPTweaks.LunRPTweaks;

import javax.annotation.Nullable;

public class ConfigManager {
    private final LunRPTweaks instance;

    public ConfigManager(LunRPTweaks instance) {
        this.instance = instance;
    }

    public boolean requireShift(){
        return instance.getConfig().getBoolean("require-shift", true);
    }

    public boolean cooldownEnabled(){
        return instance.getConfig().getBoolean("cooldown.enabled", false);
    }

    public long cooldownMillis() {
        return instance.getConfig().getLong("cooldown.millis", 1500L);
    }

    @Nullable
    public Sound getSound(String ctg){
        String path = "sounds." + ctg;
        String str = instance.getConfig().getString(path, "").toUpperCase().trim();
        if (str.isEmpty()) return null;
        try {
            return Sound.valueOf(str);
        } catch (IllegalArgumentException e) {
            instance.getLogger().warning("[LunRPTweaks] Invalid sound in config at " + path + " = " + str);
            return null;
        }
    }

    public float getVolume() {
        return (float) instance.getConfig().getDouble("sound-settings.volume", 1.0);
    }

    public float getPitch() {
        return (float) instance.getConfig().getDouble("sound-settings.pitch", 1.0);
    }

    public int rpRadius() {
        return instance.getConfig().getInt("rp.radius", 50);
    }

    public int rpMaxMessageLength() {
        return instance.getConfig().getInt("rp.max-length", 200);
    }

    public int rollDefaultMax() {
        return instance.getConfig().getInt("roll.default-max", 100);
    }

    public int rollMaxLimit() {
        return instance.getConfig().getInt("roll.max-limit", 1000);
    }

    public String rollFormat() {
        return instance.getConfig().getString(
                "formats.roll",
                "<gray>[ROLL]</gray> <white>%player%</white> → <yellow>%result%</yellow>/<gray>%max%</gray>"
        );
    }

    public String trySuccessFormat() {
        return instance.getConfig().getString(
                "formats.try-success",
                "<green>[TRY]</green> <white>%player%</white> <italic>%text%</italic> - <green>получилось</green>"
        );
    }

    public String tryFailFormat() {
        return instance.getConfig().getString(
                "formats.try-fail",
                "<red>[TRY]</red> <white>%player%</white> <italic>%text%</italic> - <red>не получилось</red>"
        );
    }

    public String meFormat() {
        return instance.getConfig().getString(
                "formats.me",
                "<gray>* <white>%player%</white> <italic>%text%</italic></gray>"
        );
    }

    public String doFormat() {
        return instance.getConfig().getString(
                "formats.do",
                "<aqua>%player%</aqua> <white>%text%</white>"
        );
    }

    public String reloadConfigFormat() {
        return instance.getConfig().getString(
                "formats.reload-config",
                "<green>[LunRPTweaks]</green> <white>Config reloaded.</white>"
        );
    }
}
