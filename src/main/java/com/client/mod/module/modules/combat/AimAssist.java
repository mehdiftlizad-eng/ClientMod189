package com.client.mod.module.modules.combat;

import com.client.mod.module.Module;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import org.lwjgl.input.Mouse;

import java.util.List;

public class AimAssist extends Module {
    public static boolean onlyClicking = true;
    public static float horizontalSpeed = 10.0f;
    public static float verticalSpeed = 10.0f;
    public static float maxRange = 6.0f;
    public static float maxFov = 180.0f;

    public AimAssist() {
        super("AimAssist", "Automatically helps you aim at entities", Category.COMBAT, 0);
    }

    @Override
    public void onTick() {
        if (mc.thePlayer == null || mc.theWorld == null) return;
        if (onlyClicking && !Mouse.isButtonDown(0)) return;

        EntityLivingBase target = getBestTarget();
        if (target != null) {
            faceEntity(target, horizontalSpeed, verticalSpeed);
        }
    }

    private EntityLivingBase getBestTarget() {
        EntityLivingBase best = null;
        double closest = maxFov;

        List<Entity> loadedEntities = mc.theWorld.loadedEntityList;
        for (Entity e : loadedEntities) {
            if (e instanceof EntityLivingBase && e != mc.thePlayer && !e.isDead) {
                EntityLivingBase entity = (EntityLivingBase) e;
                if (entity.getHealth() <= 0) continue;
                double dist = mc.thePlayer.getDistanceToEntity(entity);
                if (dist > maxRange) continue;

                double fov = getFovToEntity(entity);
                if (fov < closest) {
                    closest = fov;
                    best = entity;
                }
            }
        }
        return best;
    }

    private double getFovToEntity(Entity entity) {
        double diffX = entity.posX - mc.thePlayer.posX;
        double diffZ = entity.posZ - mc.thePlayer.posZ;
        double yaw = Math.toDegrees(Math.atan2(diffZ, diffX)) - 90.0D;
        double angle = MathHelper.wrapAngleTo180_double(yaw - mc.thePlayer.rotationYaw);
        return Math.abs(angle);
    }

    private void faceEntity(EntityLivingBase entity, float speedX, float speedY) {
        double diffX = entity.posX - mc.thePlayer.posX;
        double diffZ = entity.posZ - mc.thePlayer.posZ;
        double diffY = (entity.posY + entity.getEyeHeight()) - (mc.thePlayer.posY + mc.thePlayer.getEyeHeight());

        double dist = MathHelper.sqrt_double(diffX * diffX + diffZ * diffZ);
        float yaw = (float) (Math.atan2(diffZ, diffX) * 180.0D / Math.PI) - 90.0F;
        float pitch = (float) (-(Math.atan2(diffY, dist) * 180.0D / Math.PI));

        mc.thePlayer.rotationYaw = limitAngleChange(mc.thePlayer.rotationYaw, yaw, speedX);
        mc.thePlayer.rotationPitch = limitAngleChange(mc.thePlayer.rotationPitch, pitch, speedY);
    }

    private float limitAngleChange(float current, float intended, float speed) {
        float diff = MathHelper.wrapAngleTo180_float(intended - current);
        if (diff > speed) diff = speed;
        if (diff < -speed) diff = -speed;
        return current + diff;
    }
}
