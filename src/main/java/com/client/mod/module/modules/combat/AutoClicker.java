package com.client.mod.module.modules.combat;

import com.client.mod.module.Module;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Mouse;

import java.util.Random;

public class AutoClicker extends Module {
    private long lastClick = 0;
    private long holdTicks = 0;
    private Random random = new Random();

    public static float minCps = 10f;
    public static float maxCps = 14f;

    public AutoClicker() {
        super("AutoClicker", "Automatically clicks for you", Category.COMBAT, 0);
    }

    @Override
    public void onTick() {
        if (mc.currentScreen != null || !mc.inGameHasFocus) return;
        if (!Mouse.isButtonDown(0)) return;

        long current = System.currentTimeMillis();
        long delay = (long) ((1.0 / (minCps + (maxCps - minCps) * random.nextFloat())) * 1000);

        if (current - lastClick >= delay) {
            lastClick = current;
            int keyDesc = mc.gameSettings.keyBindAttack.getKeyCode();
            KeyBinding.setKeyBindState(keyDesc, true);
            KeyBinding.onTick(keyDesc);
        }
    }
}
