package com.client.mod;

import com.client.mod.module.ModuleManager;
import com.client.mod.ui.GuiClientMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;

@Mod(modid = ClientMod.MODID, version = ClientMod.VERSION, name = ClientMod.NAME)
public class ClientMod {
    public static final String MODID = "clientmod";
    public static final String NAME = "Ported Client Mod";
    public static final String VERSION = "1.0";

    private static Minecraft mc = Minecraft.getMinecraft();
    private static KeyBinding openGuiKey = new KeyBinding("Open Client GUI", Keyboard.KEY_RSHIFT, "Ported Client");

    @EventHandler
    public void init(FMLInitializationEvent event) {
        ModuleManager.init();
        MinecraftForge.EVENT_BUS.register(this);
        // Register keybinding in net.minecraftforge.fml.client.registry.ClientRegistry if needed, or handled via InputEvent
    }

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            ModuleManager.onTick();
        }
    }

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        if (Keyboard.isKeyDown(Keyboard.KEY_RSHIFT)) {
            mc.displayGuiScreen(new GuiClientMenu());
        }
    }
}
