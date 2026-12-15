package io.quarkiverse.aitelemetry.core.deployment;

import java.util.Optional;

import org.jboss.jandex.DotName;

import io.quarkus.deployment.annotations.BuildProducer;
import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.builditem.CombinedIndexBuildItem;
import io.quarkus.deployment.builditem.OpenTelemetrySdkBuildItem;

class AiTelemetryProcessor {
    private static final DotName REGISTER_AI_SERVICE = DotName.createSimple("io.quarkiverse.langchain4j.RegisterAiService");

    @BuildStep
    void detectOpenTelemetry(Optional<OpenTelemetrySdkBuildItem> sdk,
            BuildProducer<OpenTelemetryAvailableBuildItem> producer) {
        sdk.map(OpenTelemetrySdkBuildItem::isTracingBuildTimeEnabled)
                .map(OpenTelemetryAvailableBuildItem::new)
                .ifPresent(producer::produce);
    }

    @BuildStep
    void detectLangChain4j(CombinedIndexBuildItem index, BuildProducer<LangChain4jAvailableBuildItem> producer) {
        var marker = index.getIndex()
                .getClassByName(REGISTER_AI_SERVICE);
        if (marker != null) {
            producer.produce(new LangChain4jAvailableBuildItem());
        }
    }
}
