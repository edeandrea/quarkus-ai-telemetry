package io.quarkiverse.aitelemetry.core.deployment;

import io.quarkus.builder.item.SimpleBuildItem;

/**
 * Produced when Quarkus supplies an {@link io.quarkus.deployment.builditem.OpenTelemetrySdkBuildItem}.
 * The item is absent when the OpenTelemetry extension is missing or globally disabled
 * with {@code quarkus.otel.enabled=false}.
 */
public final class OpenTelemetryAvailableBuildItem extends SimpleBuildItem {
    private final boolean tracingEnabled;

    OpenTelemetryAvailableBuildItem(boolean tracingEnabled) {
        this.tracingEnabled = tracingEnabled;
    }

    /**
     * Disabling tracing with {@code quarkus.otel.traces.enabled=false} leaves the item present
     * with this flag set to {@code false}. The runtime setting {@code quarkus.otel.sdk.disabled}
     * has no effect on this flag.
     *
     * @return {@code true} if OpenTelemetry tracing is enabled at build time
     */
    public boolean isTracingEnabled() {
        return tracingEnabled;
    }
}
