package io.quarkiverse.aitelemetry.core.deployment;

import static org.assertj.core.api.Assertions.assertThat;

import org.eclipse.microprofile.config.ConfigProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import io.quarkus.test.QuarkusExtensionTest;

class OpenTelemetrySdkDisabledTests extends BaseOpenTelemetryTests {
    @RegisterExtension
    static final QuarkusExtensionTest extensionTest = withOpenTelemetry(state -> assertThat(state)
            .contains(true))
            .overrideRuntimeConfigKey("quarkus.otel.sdk.disabled", "true");

    @Test
    void reportsBuildTimeTracingWhenSdkIsDisabledAtRuntime() {
        assertThat(ConfigProvider.getConfig()
                .getValue("quarkus.otel.sdk.disabled", Boolean.class))
                .isTrue();
    }
}
