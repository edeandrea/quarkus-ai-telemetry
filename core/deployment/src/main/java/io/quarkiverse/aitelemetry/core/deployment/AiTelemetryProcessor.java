package io.quarkiverse.aitelemetry.core.deployment;

import java.util.Optional;

import io.quarkus.deployment.annotations.BuildProducer;
import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.builditem.OpenTelemetrySdkBuildItem;

class AiTelemetryProcessor {
    @BuildStep
    void detectOpenTelemetry(Optional<OpenTelemetrySdkBuildItem> sdk,
            BuildProducer<OpenTelemetryBuildItem> producer) {
        sdk.map(OpenTelemetrySdkBuildItem::isTracingBuildTimeEnabled)
                .map(OpenTelemetryBuildItem::new)
                .ifPresent(producer::produce);
    }
}
