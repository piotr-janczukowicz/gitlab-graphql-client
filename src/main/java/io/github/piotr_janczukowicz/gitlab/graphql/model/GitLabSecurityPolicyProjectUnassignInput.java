package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityPolicyProjectUnassignInput(
        @Nullable String clientMutationId,
        @Nullable String fullPath,
        @Deprecated(since = "14.10") @Nullable String projectPath) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("projectPath", projectPath)
                .build();
    }
}
