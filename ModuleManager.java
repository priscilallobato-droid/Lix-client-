package br.com.lixclient.module;

import br.com.lixclient.module.impl.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<Module>();

    public void register(Module module) { modules.add(module); }
    public List<Module> getModules() { return Collections.unmodifiableList(modules); }

    public void registerDefaults() {
        register(new ToggleSprintModule());
        register(new NoHurtCamModule());
        register(new FreeLookModule());
        register(new TntTimerModule());
        register(new TimberModule());
        register(new BlockOverlayModule());
        register(new PotionEffectsModule());
        register(new ScoreboardModule());
        register(new GuiScaleModule());
        register(new TitlesModule());
        register(new NameTagsModule());
        register(new TimeChangerModule());
        register(new HudModule());
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        for (Module module : modules) if (module.isEnabled()) module.onUpdate();
    }
}
