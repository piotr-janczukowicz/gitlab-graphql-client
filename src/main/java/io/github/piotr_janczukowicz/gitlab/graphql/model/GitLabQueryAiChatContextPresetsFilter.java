package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabQueryAiChatContextPresetsFilter(
        @Nullable Integer questionCount,
        @Nullable String url,
        @Nullable String resourceId,
        @Nullable String projectId,
        @Nullable String namespaceId,
        @Nullable String foundationalAgentReference) {}
