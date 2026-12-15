package io.quarkiverse.aitelemetry.core.deployment;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import io.quarkus.maven.dependency.ArtifactKey;
import io.quarkus.test.QuarkusExtensionTest;

class OpenTelemetryAbsentTests extends BaseOpenTelemetryTests {
    @RegisterExtension
    static final QuarkusExtensionTest extensionTest = withTracingConsumer(state -> assertThat(state)
            .isEmpty())
            .setExcludedDependencies(Set.of(
                    ArtifactKey.of("io.quarkus", "quarkus-opentelemetry"),
                    ArtifactKey.of("io.quarkus", "quarkus-opentelemetry-deployment")));

    @Test
    void standaloneApiDoesNotProduceBuildItem() {
        assertThat(getClass()
                .getResource("/io/opentelemetry/api/OpenTelemetry.class"))
                .isNotNull();
    }
}
