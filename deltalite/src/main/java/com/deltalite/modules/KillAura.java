package com.deltalite.modules;

import com.deltalite.Module;
import com.deltalite.Targeting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;

public class KillAura extends Module {
    public double range = 3.8;          // vanilla reach is ~3.0
    public float minCooldown = 0.92f;   // attack-strength threshold (1.0 = full)
    public boolean rotate = true;
    public float rotateSpeed = 45f;     // max degrees per tick

    public KillAura() { super("KillAura"); }

    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.currentScreen != null) return;
        LivingEntity t = Targeting.nearest(mc, range);
        if (t == null) return;
        if (rotate) Targeting.smoothLook(mc, Targeting.aimPoint(t), rotateSpeed);
        if (mc.player.getAttackCooldownProgress(0.5f) >= minCooldown) {
            mc.interactionManager.attackEntity(mc.player, t);
            mc.player.swingHand(Hand.MAIN_HAND);
        }
    }
}
