package de.superwelt;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.entity.EntityRendererFactories;
import net.minecraft.client.render.entity.HuskEntityRenderer;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class SuperweltClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Superwelt.MOBS.forEach(t -> EntityRendererFactories.register(t, HuskEntityRenderer::new));
        KeyBinding key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.superwelt.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G, KeyBinding.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(c -> {
            while (key.wasPressed()) if (c.player != null) c.setScreen(new CheatScreen());
        });
    }
}
