package dev.vortexia.optimizer;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.opengl.GL11;

public class SettingsScreen extends Screen {
    private String gpu = "";

    public SettingsScreen() { super(Component.literal("VORTEXIA OPTIMIZER")); }

    @Override
    protected void init() {
        Config c = Config.INSTANCE;
        gpu = String.valueOf(GL11.glGetString(GL11.GL_RENDERER));
        add(50, "Profile: " + c.profile, () -> {
            Config.Profile[] all = Config.Profile.values();
            c.apply(all[(c.profile.ordinal() + 1) % all.length]);
        });
        add(74, "Item render distance: " + (c.itemDistance == 0 ? "Vanilla" : c.itemDistance + " blocks"), () -> {
            c.profile = Config.Profile.CUSTOM;
            c.itemDistance = c.itemDistance >= 96 ? 0 : c.itemDistance + 16;
        });
        add(98, "Performance HUD: " + (c.hud ? "ON" : "OFF"), () -> c.hud = !c.hud);
        add(122, "Particles per tick: " + (c.particleLimit == 0 ? "Vanilla" : c.particleLimit), () -> {
            c.profile = Config.Profile.CUSTOM;
            c.particleLimit = c.particleLimit == 0 ? 80 : c.particleLimit == 80 ? 200 : 0;
        });
        add(146, "Smooth chunk updates: " + (c.smoothChunks ? "ON" : "OFF"), () -> {
            c.profile = Config.Profile.CUSTOM;
            c.smoothChunks = !c.smoothChunks;
        });
        add(178, "Done", this::onClose);
    }

    private void add(int y, String label, Runnable action) {
        addRenderableWidget(Button.builder(Component.literal(label), b -> {
            action.run();
            Chunks.apply();
            Config.INSTANCE.save();
            if (minecraft.screen == this) rebuildWidgets();
        }).bounds(width / 2 - 110, y, 220, 20).build());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(font, title, width / 2, 16, 0xFF50E3A4);
        g.drawCenteredString(font, "CPU threads: " + Runtime.getRuntime().availableProcessors() + " | " + gpu,
                width / 2, 32, 0xFFAAAAAA);
    }
}
