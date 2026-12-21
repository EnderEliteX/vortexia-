package dev.vortexia.optimizer;

import java.util.Arrays;

public final class Stats {
    private static final float[] FRAMES = new float[2000];
    private static int next, count;
    private static long last, lastCalc;
    public static float frameMs, avgFps, lowFps;

    public static void frame() {
        long now = System.nanoTime();
        float ms = (now - last) / 1_000_000f;
        last = now;
        if (ms <= 0 || ms > 1000) return;
        frameMs = ms;
        FRAMES[next] = ms;
        next = (next + 1) % FRAMES.length;
        if (count < FRAMES.length) count++;
        if (now - lastCalc < 1_000_000_000L) return;
        lastCalc = now;
        float[] s = Arrays.copyOf(FRAMES, count);
        Arrays.sort(s);
        float total = 0, worst = 0;
        for (float f : s) total += f;
        int n = Math.max(1, count / 100);
        for (int i = count - n; i < count; i++) worst += s[i];
        avgFps = 1000f * count / total;
        lowFps = 1000f * n / worst;
    }
}
