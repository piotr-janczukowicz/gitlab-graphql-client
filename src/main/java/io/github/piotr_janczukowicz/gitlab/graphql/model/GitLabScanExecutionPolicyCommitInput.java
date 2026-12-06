package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabScanExecutionPolicyCommitInput(
        @Nullable String clientMutationId,
        @Nullable String fullPath,
        @Deprecated(since = "14.10") @Nullable String projectPath,
        String policyYaml,
        GitLabMutationOperationMode operationMode,
        String name) {
    public GitLabScanExecutionPolicyCommitInput {
        requireNonNull(policyYaml, "policyYaml");
        requireNonNull(operationMode, "operationMode");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("projectPath", projectPath)
                .value("policyYaml", policyYaml)
                .value("operationMode", operationMode, GitLabMutationOperationMode::value)
                .value("name", name)
                .build();
    }
}
