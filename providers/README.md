# Providers

`quarkus-ai-telemetry-providers-parent` (packaging `pom`) aggregates one module per observability provider.

Part of [Quarkus AI Telemetry](../README.md).

## Why it exists

Every provider has runtime and deployment modules, any provider-specific helpers, and its own README, CONTEXT.md and documentation.
Providers depend on [core](../core/README.md) for build-time detection of OpenTelemetry and Quarkus LangChain4j.
Each provider controls its own exporters and capture defaults. See [Adding a Provider](../docs/modules/ROOT/pages/adding-a-provider.adoc) for the dependencies and build steps.

## Providers

| Module | Status | Purpose |
|--------|--------|---------|
| [`langfuse`](langfuse/README.md) | Available | Integrates [Langfuse](https://langfuse.com) |

## Build

```shell
./mvnw -pl providers -am install -DskipTests
```
