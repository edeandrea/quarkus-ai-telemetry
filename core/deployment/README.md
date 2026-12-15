# Core Deployment

Part of [Quarkus AI Telemetry Core](../README.md).

Provider deployment modules depend on `quarkus-ai-telemetry-core-deployment` to share build-time
detection of optional integrations. The corresponding provider runtime modules depend on
[core runtime](../runtime/README.md).

Inject each conditional build item as `Optional<T>` in the provider's `@BuildStep` method.
The step can still run when the optional is empty. Check for the item before registering behavior
that requires the integration.
