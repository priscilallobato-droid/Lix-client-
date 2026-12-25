package br.com.lixclient.module.impl;

import br.com.lixclient.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;

public class ToggleSprintModule extends Module {
    private boolean sprinting;
    public ToggleSprintModule() { super("Toggle Sprint", "Mantém a corrida ativada"); }

    @Override public void onUpdate() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null) return;
        if (mc.gameSettings.keyBindSprint.isKeyDown()) sprinting = !sprinting;
        if (sprinting) KeyBinding.setKeyBindState(mc.gameSettings.keyBindSprint.getKeyCode(), true);
    }

    @Override protected void onDisable() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.gameSettings != null)
            KeyBinding.setKeyBindState(mc.gameSettings.keyBindSprint.getKeyCode(), false);
        sprinting = false;
    }
}
