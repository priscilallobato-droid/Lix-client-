package br.com.lixclient.ui;

import br.com.lixclient.LixClient;
import br.com.lixclient.module.Module;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;

public class ClientClickGui extends GuiScreen {
    private static final int START_ID = 100;

    @Override
    public void initGui() {
        buttonList.clear();
        int y = 35;
        for (Module module : LixClient.MODULES.getModules()) {
            buttonList.add(new GuiButton(START_ID + buttonList.size(), width / 2 - 100, y,
                    200, 20, module.getName() + ": " + (module.isEnabled() ? "ON" : "OFF")));
            y += 23;
        }
        buttonList.add(new GuiButton(1, width / 2 - 100, height - 28, 200, 20, "Fechar"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 1) {
            mc.displayGuiScreen(null);
            return;
        }
        int index = button.id - START_ID;
        if (index >= 0 && index < LixClient.MODULES.getModules().size()) {
            LixClient.MODULES.getModules().get(index).toggle();
            initGui();
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "LixClient", width / 2, 12, 0xFF8B7CFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override public boolean doesGuiPauseGame() { return false; }
}
