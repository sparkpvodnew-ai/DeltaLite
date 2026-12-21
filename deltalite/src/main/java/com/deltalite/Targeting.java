package com.deltalite;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class Targeting {
    private Targeting() {}

    /** Shared settings (edit here, or hook up your own GUI later). */
    public static boolean targetPlayers = true;
    public static boolean targetMobs = true;
    public static boolean throughWalls = false;

    public static boolean valid(MinecraftClient mc, Entity e, double range) {
        if (!(e instanceof LivingEntity le) || e == mc.player) return false;
        if (!le.isAlive() || le.getHealth() <= 0) return false;
        if (le instanceof PlayerEntity) { if (!targetPlayers) return false; }
        else if (!targetMobs) return false;
        if (mc.player.distanceTo(e) > range) return false;
        return throughWalls || mc.player.canSee(e);
    }

    /** Nearest valid target within range, or null. */
    public static LivingEntity nearest(MinecraftClient mc, double range) {
        LivingEntity best = null; double bestD = Double.MAX_VALUE;
        for (Entity e : mc.world.getEntities()) {
            if (!valid(mc, e, range)) continue;
            double d = mc.player.squaredDistanceTo(e);
            if (d < bestD) { bestD = d; best = (LivingEntity) e; }
        }
        return best;
    }

    /** Target closest to the crosshair inside a fov cone (degrees), or null. */
    public static LivingEntity closestToCrosshair(MinecraftClient mc, double range, float fov) {
        LivingEntity best = null; float bestA = fov;
        for (Entity e : mc.world.getEntities()) {
            if (!valid(mc, e, range)) continue;
            float[] r = rotationTo(mc.player.getEyePos(), aimPoint(e));
            float a = (float) Math.hypot(MathHelper.wrapDegrees(r[0] - mc.player.getYaw()),
                                         r[1] - mc.player.getPitch());
            if (a < bestA) { bestA = a; best = (LivingEntity) e; }
        }
        return best;
    }

    public static Vec3d aimPoint(Entity e) {
        return new Vec3d(e.getX(), e.getY() + e.getHeight() * 0.85, e.getZ());
    }

    /** {yaw, pitch} needed to look from 'from' at 'to'. */
    public static float[] rotationTo(Vec3d from, Vec3d to) {
        double dx = to.x - from.x, dy = to.y - from.y, dz = to.z - from.z;
        float yaw = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
        float pitch = (float) -Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));
        return new float[]{ MathHelper.wrapDegrees(yaw), MathHelper.clamp(pitch, -90f, 90f) };
    }

    /** Turn player toward target by at most maxStep degrees per call. */
    public static void smoothLook(MinecraftClient mc, Vec3d point, float maxStep) {
        float[] r = rotationTo(mc.player.getEyePos(), point);
        float dy = MathHelper.wrapDegrees(r[0] - mc.player.getYaw());
        float dp = r[1] - mc.player.getPitch();
        mc.player.setYaw(mc.player.getYaw() + MathHelper.clamp(dy, -maxStep, maxStep));
        mc.player.setPitch(MathHelper.clamp(mc.player.getPitch() + MathHelper.clamp(dp, -maxStep, maxStep), -90f, 90f));
    }
}
