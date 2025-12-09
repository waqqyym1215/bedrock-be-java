package com.waqqyy.bedrockbejava;

import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;

public class DamageUtils {

    public static void applyKnockback(LivingEntity target, Player attacker, double multiplier) {
        Vector dir = target.getLocation().toVector().subtract(attacker.getLocation().toVector()).normalize();
        double kb = 0.42 * multiplier;
        Vector vel = new Vector(dir.getX() * kb, 0.18, dir.getZ() * kb);
        target.setVelocity(vel);
    }

    public static boolean isHoldingShield(Player p) {
        try {
            return p.getInventory().getItemInOffHand() != null && p.getInventory().getItemInOffHand().getType().name().contains("SHIELD");
        } catch (Exception ex) {
            return false;
        }
    }
}
