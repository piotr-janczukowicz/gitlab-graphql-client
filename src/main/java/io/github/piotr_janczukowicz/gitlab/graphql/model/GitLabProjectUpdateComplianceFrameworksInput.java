package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectUpdateComplianceFrameworksInput(
        @Nullable String clientMutationId, String projectId, List<String> complianceFrameworkIds) {
    public GitLabProjectUpdateComplianceFrameworksInput {
        requireNonNull(projectId, "projectId");
        complianceFrameworkIds = ListUtils.copyOf(complianceFrameworkIds, "complianceFrameworkIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("complianceFrameworkIds", complianceFrameworkIds)
                .build();
    }
}
