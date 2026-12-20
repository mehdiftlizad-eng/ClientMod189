package com.client.mod.module;

import com.client.mod.module.modules.combat.*;
import com.client.mod.module.modules.movement.*;
import com.client.mod.module.modules.utils.*;
import com.client.mod.module.modules.world.*;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private static List<Module> modules = new ArrayList<>();

    public static void init() {
        // Combat
        modules.add(new AimAssist());
        modules.add(new AutoClicker());
        modules.add(new Velocity());
        modules.add(new Reach());
        modules.add(new BlockHit());

        // Movement
        modules.add(new Sprint());
        modules.add(new WTap());
        modules.add(new JumpReset());
        modules.add(new NoJumpDelay());
        modules.add(new Stap());

        // Utils
        modules.add(new FastPlace());
        modules.add(new ChestStealer());
        modules.add(new Refill());
        modules.add(new AutoTool());
        modules.add(new BridgeAssist());
        modules.add(new Backtrack());
        modules.add(new ThrowPot());
        modules.add(new RightClicker());
        modules.add(new NoItemRelease());

        // World
        modules.add(new Friends());
    }

    public static List<Module> getModules() {
        return modules;
    }

    public static Module getModuleByName(String name) {
        for (Module m : modules) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    public static void onTick() {
        for (Module m : modules) {
            if (m.isEnabled()) {
                m.onTick();
            }
        }
    }
}
