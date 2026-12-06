package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectSecretsPermissionDeleteInput(
        @Nullable String clientMutationId, String projectPath, GitLabPrincipalInput principal) {
    public GitLabProjectSecretsPermissionDeleteInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(principal, "principal");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("principal", principal, GitLabPrincipalInput::toVariable)
                .build();
    }
}
