package dev.vortexia.optimizer;

public final class Particles {
    private static int added;

    public static void tick() { added = 0; }

    public static boolean allow() {
        int limit = Config.INSTANCE.particleLimit;
        return limit <= 0 || added++ < limit;
    }
}
