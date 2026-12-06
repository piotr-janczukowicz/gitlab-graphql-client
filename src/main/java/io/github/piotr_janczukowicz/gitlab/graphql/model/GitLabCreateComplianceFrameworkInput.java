package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCreateComplianceFrameworkInput(
        @Nullable String clientMutationId, String namespacePath, GitLabComplianceFrameworkInput params) {
    public GitLabCreateComplianceFrameworkInput {
        requireNonNull(namespacePath, "namespacePath");
        requireNonNull(params, "params");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("params", params, GitLabComplianceFrameworkInput::toVariable)
                .build();
    }
}
