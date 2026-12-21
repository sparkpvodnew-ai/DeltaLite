package com.deltalite.modules;

import com.deltalite.Module;
import com.deltalite.Targeting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class TriggerBot extends Module {
    public float minCooldown = 0.95f;

    public TriggerBot() { super("TriggerBot"); }

    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.currentScreen != null) return;
        if (!(mc.crosshairTarget instanceof EntityHitResult hit) || hit.getType() != HitResult.Type.ENTITY) return;
        Entity e = hit.getEntity();
        if (!Targeting.valid(mc, e, 6.0)) return;
        if (mc.player.getAttackCooldownProgress(0.5f) >= minCooldown) {
            mc.interactionManager.attackEntity(mc.player, e);
            mc.player.swingHand(Hand.MAIN_HAND);
        }
    }
}
