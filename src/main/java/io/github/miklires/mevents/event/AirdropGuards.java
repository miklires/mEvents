package io.github.miklires.mevents.event;

import java.util.List;

public record AirdropGuards(boolean requireDefeat, double minRadius, double maxRadius,
                            List<GuardDefinition> entries) {
    public static final AirdropGuards DISABLED = new AirdropGuards(false, 0, 0, List.of());

    public AirdropGuards {
        entries = List.copyOf(entries);
        if (!Double.isFinite(minRadius) || !Double.isFinite(maxRadius)
                || minRadius < 0 || maxRadius < minRadius || maxRadius > 128) {
            throw new IllegalArgumentException("invalid guard spawn radius");
        }
        if (entries.stream().mapToInt(GuardDefinition::count).sum() > 100) {
            throw new IllegalArgumentException("an airdrop cannot have more than 100 guards");
        }
    }

    public boolean enabled() { return !entries.isEmpty(); }
}
