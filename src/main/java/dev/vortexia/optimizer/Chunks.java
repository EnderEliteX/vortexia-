package dev.vortexia.optimizer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.PrioritizeChunkUpdates;

public final class Chunks {
    /** Applies or restores the vanilla chunk builder setting. */
    public static void apply() {
        Config c = Config.INSTANCE;
        var option = Minecraft.getInstance().options.prioritizeChunkUpdates();
        if (c.smoothChunks) {
            if (c.previousChunkMode == null) c.previousChunkMode = option.get().name();
            option.set(PrioritizeChunkUpdates.NONE);
        } else if (c.previousChunkMode != null) {
            option.set(PrioritizeChunkUpdates.valueOf(c.previousChunkMode));
            c.previousChunkMode = null;
        }
        Minecraft.getInstance().options.save();
        c.save();
    }
}
