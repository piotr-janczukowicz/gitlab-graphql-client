package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastSiteTokenCreateInput(
        @Nullable String clientMutationId,
        String fullPath,
        @Nullable String targetUrl) {
    public GitLabDastSiteTokenCreateInput {
        requireNonNull(fullPath, "fullPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("targetUrl", targetUrl)
                .build();
    }
}
