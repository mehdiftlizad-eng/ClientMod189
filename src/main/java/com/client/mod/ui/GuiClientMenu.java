package com.client.mod.ui;

import com.client.mod.module.Module;
import com.client.mod.module.ModuleManager;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.StatCollector;

import java.io.IOException;

public class GuiClientMenu extends GuiScreen {
    @Override
    public void initGui() {
        this.buttonList.clear();
        int y = 40;
        for (Module m : ModuleManager.getModules()) {
            this.buttonList.add(new GuiButton(m.hashCode(), this.width / 2 - 100, y, 200, 20, m.getName() + ": " + (m.isEnabled() ? "§aENABLED" : "§cDISABLED")));
            y += 24;
            if (y > this.height - 40) break;
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        for (Module m : ModuleManager.getModules()) {
            if (m.hashCode() == button.id) {
                m.toggle();
                button.displayString = m.getName() + ": " + (m.isEnabled() ? "§aENABLED" : "§cDISABLED");
                break;
            }
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, "Ported Client Mod (1.8.9)", this.width / 2, 15, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
