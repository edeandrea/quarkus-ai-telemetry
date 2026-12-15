package io.quarkiverse.aitelemetry.core.deployment;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import io.quarkus.bootstrap.classloading.QuarkusClassLoader;
import io.quarkus.test.QuarkusExtensionTest;

class BothIntegrationsAbsentTests extends BaseAiTelemetryTests {
    @RegisterExtension
    static final QuarkusExtensionTest extensionTest = withTracingConsumer(state -> assertThat(state)
            .isEmpty())
            .addBuildChainCustomizer(chain -> registerLangChain4jConsumer(chain, marker -> assertThat(marker)
                    .isEmpty()))
            .setExcludedDependencies(Set.of(OPEN_TELEMETRY, OPEN_TELEMETRY_DEPLOYMENT, LANGCHAIN4J, LANGCHAIN4J_DEPLOYMENT));

    @Test
    void producesNeitherBuildItemWithoutTheExtensions() {
        assertThat(QuarkusClassLoader.isClassPresentAtRuntime("io.quarkiverse.langchain4j.RegisterAiService"))
                .isFalse();
    }
}
