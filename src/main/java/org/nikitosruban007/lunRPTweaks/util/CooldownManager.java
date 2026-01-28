package org.nikitosruban007.lunRPTweaks.util;

import java.util.HashMap;
import java.util.UUID;

public class CooldownManager {

    private final HashMap<UUID, Long> cooldown = new HashMap<>();

    public boolean isCooldownActive(UUID uuid, long cooldownMillis){
        Long time = cooldown.get(uuid);
        if (time == null) return false;
        long now = System.currentTimeMillis();
        return (now - time) < cooldownMillis;
    }

    public void setCooldown(UUID uuid){
        cooldown.put(uuid, System.currentTimeMillis());
    }
}
