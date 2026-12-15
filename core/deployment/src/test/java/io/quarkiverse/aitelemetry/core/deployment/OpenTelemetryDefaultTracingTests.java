package io.quarkiverse.aitelemetry.core.deployment;

import static org.assertj.core.api.Assertions.assertThat;

import org.eclipse.microprofile.config.ConfigProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import io.quarkus.test.QuarkusExtensionTest;

class OpenTelemetryDefaultTracingTests extends BaseAiTelemetryTests {
    @RegisterExtension
    static final QuarkusExtensionTest extensionTest = withOpenTelemetry(state -> assertThat(state)
            .contains(true))
            .addBuildChainCustomizer(chain -> registerLangChain4jConsumer(chain, marker -> assertThat(marker)
                    .isPresent()))
            .addBuildChainCustomizer(chain -> registerSecondTracingConsumer(chain, state -> assertThat(state)
                    .contains(true)));

    @Test
    void bothTracingConsumersSeeTracingEnabledByDefault() {
        assertThat(ConfigProvider.getConfig()
                .getValue("quarkus.otel.traces.enabled", Boolean.class))
                .isTrue();
    }
}
