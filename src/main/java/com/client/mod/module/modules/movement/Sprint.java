package com.client.mod.module.modules.movement;

import com.client.mod.module.Module;

public class Sprint extends Module {
    public Sprint() {
        super("Sprint", "Automatically sprints", Category.MOVEMENT, 0);
    }

    @Override
    public void onTick() {
        if (mc.thePlayer != null && !mc.thePlayer.isSprinting() && mc.thePlayer.moveForward > 0) {
            mc.thePlayer.setSprinting(true);
        }
    }
}
