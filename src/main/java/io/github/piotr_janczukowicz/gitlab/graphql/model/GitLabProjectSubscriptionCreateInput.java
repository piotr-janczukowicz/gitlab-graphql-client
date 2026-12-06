package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectSubscriptionCreateInput(
        @Nullable String clientMutationId, String projectPath, String upstreamPath) {
    public GitLabProjectSubscriptionCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(upstreamPath, "upstreamPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("upstreamPath", upstreamPath)
                .build();
    }
}
