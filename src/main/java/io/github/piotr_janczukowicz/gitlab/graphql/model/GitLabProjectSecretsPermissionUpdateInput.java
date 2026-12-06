package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectSecretsPermissionUpdateInput(
        @Nullable String clientMutationId,
        String projectPath,
        GitLabPrincipalInput principal,
        List<GitLabSecretsManagementAction> actions,
        @Nullable LocalDate expiredAt) {
    public GitLabProjectSecretsPermissionUpdateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(principal, "principal");
        actions = ListUtils.copyOf(actions, "actions");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("principal", principal, GitLabPrincipalInput::toVariable)
                .values("actions", actions, GitLabSecretsManagementAction::value)
                .value("expiredAt", expiredAt, Object::toString)
                .build();
    }
}
