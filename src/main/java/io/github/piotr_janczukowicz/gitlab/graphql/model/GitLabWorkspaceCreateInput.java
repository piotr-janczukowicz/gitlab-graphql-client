package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabWorkspaceCreateInput(
        @Nullable String clientMutationId,
        String clusterAgentId,
        String desiredState,
        @Deprecated(since = "17.5") @Nullable String editor,
        @Deprecated(since = "17.9") @Nullable Integer maxHoursBeforeTermination,
        String projectId,
        @Deprecated(since = "17.8") @Nullable String devfileRef,
        @Nullable String projectRef,
        @Nullable String devfilePath,
        @Deprecated(since = "18.0") @Nullable List<GitLabWorkspaceVariableInput> variables,
        @Experimental @Nullable List<GitLabWorkspaceVariableInput> workspaceVariables) {
    public GitLabWorkspaceCreateInput {
        requireNonNull(clusterAgentId, "clusterAgentId");
        requireNonNull(desiredState, "desiredState");
        requireNonNull(projectId, "projectId");
        variables = ListUtils.copy(variables);
        workspaceVariables = ListUtils.copy(workspaceVariables);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("clusterAgentId", clusterAgentId)
                .value("desiredState", desiredState)
                .value("editor", editor)
                .value("maxHoursBeforeTermination", maxHoursBeforeTermination)
                .value("projectId", projectId)
                .value("devfileRef", devfileRef)
                .value("projectRef", projectRef)
                .value("devfilePath", devfilePath)
                .values("variables", variables, GitLabWorkspaceVariableInput::toVariable)
                .values("workspaceVariables", workspaceVariables, GitLabWorkspaceVariableInput::toVariable)
                .build();
    }
}
