package com.diyforge.extensions.diyforge40;

import java.time.Instant;
import java.util.Objects;

/**
 * Add project version history
 *
 * Track project revisions with version numbers, summaries and timestamps.
 *
 * Standalone extension foundation for DIYForge.
 */
public final class PROJECT_VERSION_HISTORY {

    private final String id;
    private final String name;
    private final String description;
    private final Instant createdAt;
    private boolean active;

    public PROJECT_VERSION_HISTORY(
            String id,
            String name,
            String description) {

        this.id = requireText(id, "id");
        this.name = requireText(name, "name");
        this.description = Objects.requireNonNull(description, "description");
        this.createdAt = Instant.now();
        this.active = true;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return "DIYForgeExtension{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", active=" + active +
                '}';
    }
}
