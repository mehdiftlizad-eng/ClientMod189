package com.client.mod.module.modules.combat;

import com.client.mod.module.Module;

public class Velocity extends Module {
    public static float horizontal = 0.0f;
    public static float vertical = 0.0f;
    public static int chance = 100;

    public static Velocity INSTANCE;

    public Velocity() {
        super("Velocity", "Reduces knockback", Category.COMBAT, 0);
        INSTANCE = this;
    }
}
