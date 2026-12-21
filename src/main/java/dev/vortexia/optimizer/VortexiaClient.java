package dev.vortexia.optimizer;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class VortexiaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("vortexia_optimizer", "main"));
        KeyMapping open = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "Open Vortexia Optimizer", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_O, category));
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            Particles.tick();
            while (open.consumeClick()) mc.setScreen(new SettingsScreen());
        });
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("vortexia_optimizer", "hud"), (g, delta) -> {
            Stats.frame();
            if (!Config.INSTANCE.hud) return;
            Minecraft mc = Minecraft.getInstance();
            Runtime r = Runtime.getRuntime();
            long used = (r.totalMemory() - r.freeMemory()) >> 20;
            g.drawString(mc.font, String.format("FPS %d | Avg %.0f | 1%% Low %.0f",
                    mc.getFps(), Stats.avgFps, Stats.lowFps), 4, 4, 0xFF50E3A4);
            g.drawString(mc.font, String.format("Frame %.1f ms | RAM %d/%d MB",
                    Stats.frameMs, used, r.maxMemory() >> 20), 4, 15, 0xFFFFFFFF);
        });
    }
}
