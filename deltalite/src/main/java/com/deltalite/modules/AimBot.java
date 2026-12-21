package com.deltalite.modules;

import com.deltalite.Module;
import com.deltalite.Targeting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;

public class AimBot extends Module {
    public double range = 5.0;
    public float fov = 70f;       // only targets inside this cone
    public float speed = 8f;      // degrees per tick, lower = more human-like
    public boolean onlyWhileAttackHeld = false;

    public AimBot() { super("AimBot"); }

    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null || mc.currentScreen != null) return;
        if (onlyWhileAttackHeld && !mc.options.attackKey.isPressed()) return;
        LivingEntity t = Targeting.closestToCrosshair(mc, range, fov);
        if (t != null) Targeting.smoothLook(mc, Targeting.aimPoint(t), speed);
    }
}
