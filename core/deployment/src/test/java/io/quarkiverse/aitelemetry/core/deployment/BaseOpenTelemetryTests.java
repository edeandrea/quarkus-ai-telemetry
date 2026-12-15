package io.quarkiverse.aitelemetry.core.deployment;

import java.util.Optional;
import java.util.function.Consumer;

import io.quarkus.builder.BuildChainBuilder;
import io.quarkus.builder.ConsumeFlag;
import io.quarkus.builder.ConsumeFlags;
import io.quarkus.builder.item.SimpleBuildItem;
import io.quarkus.test.QuarkusExtensionTest;

abstract class BaseOpenTelemetryTests {
    static QuarkusExtensionTest withOpenTelemetry(Consumer<Optional<Boolean>> assertion) {
        return withTracingConsumer(assertion)
                .overrideConfigKey("quarkus.otel.exporter.otlp.enabled", "false");
    }

    static QuarkusExtensionTest withTracingConsumer(Consumer<Optional<Boolean>> assertion) {
        return new QuarkusExtensionTest()
                .withEmptyApplication()
                .addBuildChainCustomizer(chain -> registerTracingConsumer(chain, new FirstConsumerBuildItem(), assertion));
    }

    static void registerSecondTracingConsumer(BuildChainBuilder chain, Consumer<Optional<Boolean>> assertion) {
        registerTracingConsumer(chain, new SecondConsumerBuildItem(), assertion);
    }

    private static void registerTracingConsumer(BuildChainBuilder chain, SimpleBuildItem output,
            Consumer<Optional<Boolean>> assertion) {
        chain.addBuildStep(context -> {
            var tracingState = Optional.ofNullable(context.consume(OpenTelemetryBuildItem.class))
                    .map(OpenTelemetryBuildItem::isTracingEnabled);
            assertion.accept(tracingState);
            context.produce(output);
        })
                .consumes(OpenTelemetryBuildItem.class, ConsumeFlags.of(ConsumeFlag.OPTIONAL))
                .produces(output.getClass())
                .build()
                .addFinal(output.getClass());
    }

    private static final class FirstConsumerBuildItem extends SimpleBuildItem {
    }

    private static final class SecondConsumerBuildItem extends SimpleBuildItem {
    }
}
