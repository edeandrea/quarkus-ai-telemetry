package io.quarkiverse.aitelemetry.langfuse.otel;

import io.quarkiverse.aitelemetry.langfuse.config.LangfuseConfig;
import io.quarkus.arc.BeanCreator;
import io.quarkus.arc.SyntheticCreationalContext;
import io.quarkus.opentelemetry.runtime.config.runtime.OTelRuntimeConfig;
import io.quarkus.tls.TlsConfigurationRegistry;
import io.vertx.core.Vertx;

/**
 * Creates the synthetic {@link LangfuseSpanProcessor} bean for {@code export-target=ALL}.
 * <p>
 * Langfuse registers the bean when both OpenTelemetry tracing and the Langfuse integration
 * are enabled at build time. With {@code quarkus.otel.sdk.disabled=true} at runtime,
 * the creator returns {@link LangfuseSpanProcessor#noop()}.
 * <p>
 * Public only so that the synthetic bean's generated creator bytecode can instantiate it; this is
 * not part of the extension's API.
 */
public class LangfuseSpanProcessorCreator implements BeanCreator<LangfuseSpanProcessor> {
    @Override
    public LangfuseSpanProcessor create(SyntheticCreationalContext<LangfuseSpanProcessor> context) {
        return context.getInjectedReference(OTelRuntimeConfig.class).sdkDisabled()
                ? LangfuseSpanProcessor.noop()
                : new LangfuseSpanProcessor(
                        context.getInjectedReference(LangfuseConfig.class),
                        context.getInjectedReference(Vertx.class),
                        context.getInjectedReference(TlsConfigurationRegistry.class));
    }
}
