package de.nxy.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class NXYClient implements ClientModInitializer {
    private KeyBinding mainMenuKey;
    private KeyBinding modulesKey;

    @Override
    public void onInitializeClient() {
        mainMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nxy.open_menu", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT, KeyBinding.Category.MISC));
        modulesKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nxy.open_modules", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_P, KeyBinding.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (mainMenuKey.wasPressed()) {
                if (client.currentScreen instanceof NxyHomeScreen) client.setScreen(null);
                else if (client.currentScreen == null) client.setScreen(new NxyHomeScreen());
            }
            while (modulesKey.wasPressed()) {
                if (client.currentScreen instanceof NxyModulesScreen) client.setScreen(null);
                else if (client.currentScreen == null) client.setScreen(new NxyModulesScreen());
            }
        });
    }
}
