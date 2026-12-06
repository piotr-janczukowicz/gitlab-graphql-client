package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCiJobTokenScopeRemoveGroupInput(
        @Nullable String clientMutationId, String projectPath, String targetGroupPath) {
    public GitLabCiJobTokenScopeRemoveGroupInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(targetGroupPath, "targetGroupPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("targetGroupPath", targetGroupPath)
                .build();
    }
}
