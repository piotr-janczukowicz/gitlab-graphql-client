package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabProjectSetComplianceFrameworkInput(
        @Nullable String clientMutationId,
        String projectId,
        @Nullable OptionalNull<String> complianceFrameworkId) {
    public GitLabProjectSetComplianceFrameworkInput {
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .clearable("complianceFrameworkId", complianceFrameworkId)
                .build();
    }
}
