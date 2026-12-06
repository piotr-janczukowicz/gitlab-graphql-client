package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCiJobTokenScopeRemoveProjectInput(
        @Nullable String clientMutationId,
        String projectPath,
        String targetProjectPath,
        @Deprecated(since = "16.9") @Nullable GitLabCiJobTokenScopeDirection direction) {
    public GitLabCiJobTokenScopeRemoveProjectInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(targetProjectPath, "targetProjectPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("targetProjectPath", targetProjectPath)
                .value("direction", direction, GitLabCiJobTokenScopeDirection::value)
                .build();
    }
}
