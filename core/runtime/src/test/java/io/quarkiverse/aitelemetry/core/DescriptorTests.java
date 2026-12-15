package io.quarkiverse.aitelemetry.core;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Properties;

import org.junit.jupiter.api.Test;

class DescriptorTests {
    @Test
    void pointsToCoreDeploymentAtTheRuntimeVersion() throws IOException {
        var prefix = "io.quarkiverse.aitelemetry:quarkus-ai-telemetry-core-deployment:";
        var deployment = readExtensionProperties()
                .getProperty("deployment-artifact");
        assertThat(deployment)
                .startsWith(prefix);

        var version = deployment.substring(prefix.length());
        assertThat(readExtensionYaml())
                .contains("artifact: \"io.quarkiverse.aitelemetry:quarkus-ai-telemetry-core::jar:%s\"".formatted(version));
    }

    @Test
    void keepsCoreUnlisted() throws IOException {
        assertThat(readExtensionYaml())
                .contains("unlisted: true");
    }

    @Test
    void declaresNoCapabilities() throws IOException {
        assertThat(readExtensionProperties().stringPropertyNames())
                .noneMatch(key -> key.contains("capabilit"));
        assertThat(readExtensionYaml())
                .doesNotContain("capabilities", "provides:");
    }

    private static Properties readExtensionProperties() throws IOException {
        var properties = new Properties();
        try (var input = openDescriptorResource("/META-INF/quarkus-extension.properties")) {
            properties.load(input);
        }
        return properties;
    }

    private static String readExtensionYaml() throws IOException {
        try (var input = openDescriptorResource("/META-INF/quarkus-extension.yaml")) {
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static InputStream openDescriptorResource(String name) {
        return Objects.requireNonNull(DescriptorTests.class.getResourceAsStream(name), name);
    }
}
