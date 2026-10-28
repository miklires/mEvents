package io.github.miklires.mevents.event;

import java.util.random.RandomGenerator;

public record RandomArea(boolean enabled, int minX, int maxX, int minZ, int maxZ) {
    public static final RandomArea DISABLED = new RandomArea(false, 0, 0, 0, 0);

    public RandomArea {
        if (enabled && (minX > maxX || minZ > maxZ)) {
            throw new IllegalArgumentException("invalid random area bounds");
        }
        if (enabled && (minX < -30_000_000 || maxX > 30_000_000
                || minZ < -30_000_000 || maxZ > 30_000_000)) {
            throw new IllegalArgumentException("random area is outside Minecraft world limits");
        }
        if (enabled && ((long) maxX - minX > 60_000_000L || (long) maxZ - minZ > 60_000_000L)) {
            throw new IllegalArgumentException("random area is too large");
        }
    }

    public Position select(RandomGenerator random, int fallbackX, int y, int fallbackZ) {
        if (!enabled) return new Position(fallbackX, y, fallbackZ);
        return new Position(random.nextInt(minX, maxX + 1), y, random.nextInt(minZ, maxZ + 1));
    }

    public record Position(int x, int y, int z) {}
}
