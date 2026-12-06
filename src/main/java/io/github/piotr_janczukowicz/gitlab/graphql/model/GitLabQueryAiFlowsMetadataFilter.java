package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryAiFlowsMetadataFilter(
        @Nullable String namespaceId,
        @Nullable String projectId,
        @Nullable GitLabAiFlowsMetadataClientType clientType) {}
