package dev.vortexia.optimizer;

import com.google.gson.Gson;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public class Config {
    public enum Profile {
        BALANCED(0), PERFORMANCE(64), ULTRA(32), GRAPHICS(0), CUSTOM(-1);
        final int itemDistance;
        Profile(int d) { itemDistance = d; }
    }

    public int version = 1;
    public Profile profile = Profile.BALANCED;
    /** Dropped-item render distance in blocks. 0 = vanilla. */
    public int itemDistance = 0;
    public boolean hud = true;
    /** Max new particles per tick. 0 = vanilla. */
    public int particleLimit = 0;
    /** Build nearby chunk updates in the background (vanilla option). */
    public boolean smoothChunks = false;
    public String previousChunkMode = null;

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("vortexia_optimizer.json");
    public static Config INSTANCE = load();

    private static Config load() {
        try {
            if (Files.exists(FILE)) {
                Config c = new Gson().fromJson(Files.readString(FILE), Config.class);
                if (c != null && c.profile != null) return c;
            }
        } catch (Exception e) {
            System.err.println("[Vortexia] Config unreadable, using defaults: " + e);
        }
        return new Config();
    }

    public void apply(Profile p) {
        profile = p;
        if (p.itemDistance >= 0) {
            itemDistance = p.itemDistance;
            particleLimit = p == Profile.PERFORMANCE ? 200 : p == Profile.ULTRA ? 80 : 0;
            smoothChunks = p == Profile.PERFORMANCE || p == Profile.ULTRA;
        }
    }

    public void save() {
        try {
            Files.writeString(FILE, new Gson().toJson(this));
        } catch (Exception e) {
            System.err.println("[Vortexia] Config save failed: " + e);
        }
    }
}
