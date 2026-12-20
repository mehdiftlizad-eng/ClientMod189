package com.client.mod.module.modules.utils;

import com.client.mod.module.Module;
import net.minecraft.item.ItemBlock;

public class FastPlace extends Module {
    public FastPlace() {
        super("FastPlace", "Removes place delay", Category.UTILS, 0);
    }

    @Override
    public void onTick() {
        if (mc.thePlayer != null && mc.thePlayer.getHeldItem() != null && mc.thePlayer.getHeldItem().getItem() instanceof ItemBlock) {
            mc.rightClickDelayTimer = 0;
        }
    }
}
