package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryAiFoundationalChatAgentsFilter(
        @Nullable String projectId, @Nullable String namespaceId) {}
