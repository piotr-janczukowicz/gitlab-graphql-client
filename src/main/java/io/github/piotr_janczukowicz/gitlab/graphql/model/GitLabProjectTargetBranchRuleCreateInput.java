package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectTargetBranchRuleCreateInput(
        @Nullable String clientMutationId, String projectId, String name, String targetBranch) {
    public GitLabProjectTargetBranchRuleCreateInput {
        requireNonNull(projectId, "projectId");
        requireNonNull(name, "name");
        requireNonNull(targetBranch, "targetBranch");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("name", name)
                .value("targetBranch", targetBranch)
                .build();
    }
}
