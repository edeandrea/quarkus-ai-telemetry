package io.quarkiverse.aitelemetry.langfuse.langchain4j;

import io.quarkus.runtime.configuration.ConfigBuilder;
import io.smallrye.config.SmallRyeConfigBuilder;

/**
 * Supplies defaults for capturing prompts, completions, tool arguments and tool results
 * in Quarkus LangChain4j spans.
 * <p>
 * Langfuse registers this builder for either export target when Quarkus LangChain4j is available
 * and both OpenTelemetry tracing and the Langfuse integration are enabled at build time.
 *
 * @see LangfuseLangchain4jConfigSourceFactory
 */
public class LangfuseLangchain4jConfigBuilder implements ConfigBuilder {
    /**
     * Registers the {@link LangfuseLangchain4jConfigSourceFactory} so application settings
     * can override individual capture defaults.
     */
    @Override
    public SmallRyeConfigBuilder configBuilder(SmallRyeConfigBuilder builder) {
        return builder.withSources(new LangfuseLangchain4jConfigSourceFactory());
    }

    /**
     * Returns the priority of this builder. The config source's ordinal determines
     * the precedence of the capture defaults.
     */
    @Override
    public int priority() {
        return Integer.MIN_VALUE + 50;
    }
}
