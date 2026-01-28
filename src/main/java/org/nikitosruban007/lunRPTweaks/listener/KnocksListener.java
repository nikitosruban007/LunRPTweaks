package org.nikitosruban007.lunRPTweaks.listener;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.nikitosruban007.lunRPTweaks.LunRPTweaks;
import org.nikitosruban007.lunRPTweaks.config.ConfigManager;
import org.nikitosruban007.lunRPTweaks.util.CooldownManager;

import java.util.Locale;
import java.util.UUID;

public class KnocksListener implements Listener {

    private final LunRPTweaks instance;
    private final ConfigManager config;
    private final CooldownManager cooldown;

    public KnocksListener(LunRPTweaks instance, ConfigManager config, CooldownManager cooldown) {
        this.instance = instance;
        this.config = config;
        this.cooldown = cooldown;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent e){
        if (e.getAction() != Action.LEFT_CLICK_BLOCK) return;

        Player player = e.getPlayer();

        if (config.requireShift() && !player.isSneaking()) return;

        Block block = e.getClickedBlock();
        if (block == null) return;

        Material type = block.getType();
        String ctg = detectCategory(type);

        if (ctg == null) return;

        if (config.cooldownEnabled()){
            UUID uuid = player.getUniqueId();
            long cooldownTime = config.cooldownMillis();
            if (cooldown.isCooldownActive(uuid, cooldownTime)) return;

            cooldown.setCooldown(uuid);
        }

        Sound sound = config.getSound(ctg);
        if (sound == null) return;

        Location loc = block.getLocation().add(0.5, 0.5, 0.5);
        loc.getWorld().playSound(loc, sound, config.getVolume(), config.getPitch());

    }


    private String detectCategory(Material m){
        String name = m.name().toUpperCase(Locale.ROOT);

        if (name.contains("GLASS")) return "glass";

        if (name.endsWith("_DOOR") || name.endsWith("_TRAPDOOR")) {
            if (name.contains("IRON")) return "iron";

            return "wood";
        }

        return null;
    }
}
