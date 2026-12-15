package io.quarkiverse.aitelemetry.core.deployment;

import static org.assertj.core.api.Assertions.assertThat;

import org.eclipse.microprofile.config.ConfigProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import io.quarkus.test.QuarkusExtensionTest;

class OpenTelemetryDefaultTracingTests extends BaseOpenTelemetryTests {
    @RegisterExtension
    static final QuarkusExtensionTest extensionTest = withOpenTelemetry(state -> assertThat(state)
            .contains(true))
            .addBuildChainCustomizer(chain -> registerSecondTracingConsumer(chain, state -> assertThat(state)
                    .contains(true)));

    @Test
    void bothConsumersSeeTracingEnabledByDefault() {
        assertThat(ConfigProvider.getConfig()
                .getValue("quarkus.otel.traces.enabled", Boolean.class))
                .isTrue();
    }
}
