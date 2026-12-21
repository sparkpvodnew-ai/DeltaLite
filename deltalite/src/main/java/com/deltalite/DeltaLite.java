package com.deltalite;

import com.deltalite.modules.AimBot;
import com.deltalite.modules.KillAura;
import com.deltalite.modules.TriggerBot;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.LinkedHashMap;
import java.util.Map;

public class DeltaLite implements ClientModInitializer {
    public static final Map<Module, KeyBinding> MODULES = new LinkedHashMap<>();

    @Override
    public void onInitializeClient() {
        // 1.21.9+ : key bindings use a KeyBinding.Category object, not a String.
        KeyBinding.Category cat = KeyBinding.Category.create(Identifier.of("deltalite", "modules"));

        add(new KillAura(),   GLFW.GLFW_KEY_R, cat);
        add(new AimBot(),     GLFW.GLFW_KEY_G, cat);
        add(new TriggerBot(), GLFW.GLFW_KEY_H, cat);

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            for (Map.Entry<Module, KeyBinding> en : MODULES.entrySet()) {
                while (en.getValue().wasPressed()) en.getKey().toggle();
                if (en.getKey().isEnabled()) en.getKey().onTick(mc);
            }
        });
    }

    private void add(Module m, int key, KeyBinding.Category cat) {
        KeyBinding kb = KeyBindingHelper.registerKeyBinding(
            new KeyBinding("key.deltalite." + m.name.toLowerCase(), InputUtil.Type.KEYSYM, key, cat));
        MODULES.put(m, kb);
    }
}
