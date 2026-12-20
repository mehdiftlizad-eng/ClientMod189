package com.client.mod.module.modules.movement;

import com.client.mod.module.Module;

public class NoJumpDelay extends Module {
    public NoJumpDelay() {
        super("NoJumpDelay", "Removes jump delay", Category.MOVEMENT, 0);
    }

    @Override
    public void onTick() {
        if (mc.thePlayer != null) {
            mc.thePlayer.jumpTicks = 0;
        }
    }
}
