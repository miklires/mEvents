package io.github.miklires.mevents.event;

import java.util.regex.Pattern;

public record GuardDefinition(String entity, int count, double health, String name) {
    private static final Pattern ENTITY_NAME = Pattern.compile("[A-Za-z0-9_]{1,64}");

    public GuardDefinition {
        if (entity == null || !ENTITY_NAME.matcher(entity).matches()) {
            throw new IllegalArgumentException("invalid guard entity");
        }
        if (count < 1 || count > 100) throw new IllegalArgumentException("invalid guard count");
        if (!Double.isFinite(health) || health <= 0 || health > 10_000_000) {
            throw new IllegalArgumentException("invalid guard health");
        }
        if (name == null || name.isBlank()) name = entity;
        if (name.length() > 80) throw new IllegalArgumentException("guard name is too long");
    }
}
