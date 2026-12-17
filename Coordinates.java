package dev.nova.module.modules;

import dev.nova.module.Category;
import dev.nova.module.Module;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class Coordinates extends Module {
    public Coordinates() {
        super("Coordinates", "Tampilkan XYZ di pojok kiri bawah.", Category.HUD);
    }

    @Override
    public void onRender(GuiGraphicsExtractor g, DeltaTracker delta) {
        var mc = mc();
        var p = mc.player;
        if (p == null) return;
        String s = String.format("XYZ: %.1f / %.1f / %.1f", p.getX(), p.getY(), p.getZ());
        int y = mc.getWindow().getGuiScaledHeight() - 12;
        g.text(mc.font, s, 4, y, 0xFFFFFFFF, true);
    }
}
