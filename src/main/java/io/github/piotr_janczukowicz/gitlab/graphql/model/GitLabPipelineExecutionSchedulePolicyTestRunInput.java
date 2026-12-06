package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabPipelineExecutionSchedulePolicyTestRunInput(
        @Nullable String clientMutationId, String policyId, String projectPath) {
    public GitLabPipelineExecutionSchedulePolicyTestRunInput {
        requireNonNull(policyId, "policyId");
        requireNonNull(projectPath, "projectPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("policyId", policyId)
                .value("projectPath", projectPath)
                .build();
    }
}
