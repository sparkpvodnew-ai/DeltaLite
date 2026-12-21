package com.deltalite;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public abstract class Module {
    public final String name;
    private boolean enabled;

    protected Module(String name) { this.name = name; }

    public boolean isEnabled() { return enabled; }

    public void toggle() {
        enabled = !enabled;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("[DeltaLite] " + name + (enabled ? " §aON" : " §cOFF")), true);
        }
        if (enabled) onEnable(); else onDisable();
    }

    protected void onEnable() {}
    protected void onDisable() {}
    public abstract void onTick(MinecraftClient mc);
}
