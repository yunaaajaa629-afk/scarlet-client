package dev.nova.module.modules;

import dev.nova.module.Category;
import dev.nova.module.Module;
import dev.nova.setting.NumberSetting;
import net.minecraft.client.gui.screens.DeathScreen;

public class AutoRespawn extends Module {
    private final NumberSetting delay = add(new NumberSetting("Delay (tick)", 5, 0, 40, 1));
    private int ticks;

    public AutoRespawn() {
        super("AutoRespawn", "Respawn otomatis saat mati.", Category.MISC);
    }

    @Override
    public void onTick() {
        var mc = mc();
        if (mc.player != null && mc.screen instanceof DeathScreen) {
            if (++ticks >= delay.getInt()) {
                mc.player.respawn();
                ticks = 0;
            }
        } else {
            ticks = 0;
        }
    }
}
