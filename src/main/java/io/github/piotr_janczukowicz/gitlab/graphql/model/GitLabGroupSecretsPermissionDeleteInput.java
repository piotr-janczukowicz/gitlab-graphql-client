package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabGroupSecretsPermissionDeleteInput(
        @Nullable String clientMutationId, String groupPath, GitLabPrincipalInput principal) {
    public GitLabGroupSecretsPermissionDeleteInput {
        requireNonNull(groupPath, "groupPath");
        requireNonNull(principal, "principal");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupPath", groupPath)
                .value("principal", principal, GitLabPrincipalInput::toVariable)
                .build();
    }
}
