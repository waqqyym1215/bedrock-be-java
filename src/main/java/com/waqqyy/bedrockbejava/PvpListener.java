package com.waqqyy.bedrockbejava;

import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import org.bukkit.configuration.file.FileConfiguration;
import org.geysermc.floodgate.api.FloodgateApi;

public class PvpListener implements Listener {

    private final BedrockBeJava plugin;
    private final double cooldownScale;
    private final double knockbackMultiplier;
    private final double reachLimit;
    private final boolean allowCrits;
    private final double shieldReduction;

    public PvpListener(BedrockBeJava plugin) {
        this.plugin = plugin;
        FileConfiguration cfg = plugin.getConfig();
        this.cooldownScale = cfg.getDouble("cooldown-scale", 0.9); // near Java default but slightly quicker for Bedrock
        this.knockbackMultiplier = cfg.getDouble("knockback-multiplier", 1.0);
        this.reachLimit = cfg.getDouble("reach-limit", 3.0);
        this.allowCrits = cfg.getBoolean("allow-crits", true);
        this.shieldReduction = cfg.getDouble("shield-block-reduction", 0.6);
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent e) {
        if (!(e.getDamager() instanceof Player attacker)) return;
        if (!(e.getEntity() instanceof LivingEntity target)) return;

        // Only affect Bedrock players (Floodgate)
        if (!FloodgateApi.getInstance().isFloodgatePlayer(attacker.getUniqueId())) return;

        // Reach check
        double dist = attacker.getLocation().distance(target.getLocation());
        if (dist > reachLimit) {
            e.setCancelled(true);
            return;
        }

        // Use Bukkit's cooled attack strength (1.9+ mechanic)
        double cooldown = attacker.getCooledAttackStrength(0.0);
        // Adjust cooldown to slightly favour Bedrock (scale < 1 = faster)
        cooldown = Math.min(1.0, cooldown / cooldownScale);
        if (cooldown < 0.2) {
            e.setCancelled(true);
            return;
        }

        double damage = e.getDamage() * cooldown;

        // Criticals: simple check for falling and not on ground (approximation)
        if (allowCrits && attacker.getFallDistance() > 0.0 && !attacker.isOnGround() && !attacker.isInsideVehicle()) {
            damage *= 1.5;
        }

        // Shield handling: if target is holding shield, reduce damage
        if (DamageUtils.isHoldingShield(attacker)) {
            damage *= (1 - shieldReduction);
        }

        e.setDamage(damage);

        // Apply knockback adjusted
        DamageUtils.applyKnockback(target, attacker, knockbackMultiplier);
    }
}
