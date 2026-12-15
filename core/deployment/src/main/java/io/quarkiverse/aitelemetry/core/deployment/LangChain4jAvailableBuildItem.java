package io.quarkiverse.aitelemetry.core.deployment;

import io.quarkus.builder.item.SimpleBuildItem;

/**
 * Indicates that Quarkus LangChain4j is available. Core produces this marker when the combined
 * index contains the {@code RegisterAiService} annotation type, even if no AI service uses it.
 */
public final class LangChain4jAvailableBuildItem extends SimpleBuildItem {
    LangChain4jAvailableBuildItem() {
    }
}
