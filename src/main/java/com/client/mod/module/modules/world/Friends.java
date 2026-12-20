package com.client.mod.module.modules.world;

import com.client.mod.module.Module;
import java.util.ArrayList;
import java.util.List;

public class Friends extends Module {
    public static List<String> friendList = new ArrayList<>();

    public Friends() {
        super("Friends", "Prevents hitting friends", Category.WORLD, 0);
    }

    public static boolean isFriend(String name) {
        return friendList.contains(name);
    }
}
