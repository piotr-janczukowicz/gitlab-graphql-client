package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityPolicyProjectAssignInput(
        @Nullable String clientMutationId,
        @Nullable String fullPath,
        @Deprecated(since = "14.10") @Nullable String projectPath,
        String securityPolicyProjectId) {
    public GitLabSecurityPolicyProjectAssignInput {
        requireNonNull(securityPolicyProjectId, "securityPolicyProjectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("projectPath", projectPath)
                .value("securityPolicyProjectId", securityPolicyProjectId)
                .build();
    }
}
