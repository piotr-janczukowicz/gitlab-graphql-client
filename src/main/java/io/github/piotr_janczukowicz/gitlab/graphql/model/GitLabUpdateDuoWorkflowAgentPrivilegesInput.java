package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabUpdateDuoWorkflowAgentPrivilegesInput(
        @Nullable String clientMutationId,
        String workflowId,
        @Nullable List<Integer> agentPrivileges,
        @Nullable List<Integer> preApprovedAgentPrivileges) {
    public GitLabUpdateDuoWorkflowAgentPrivilegesInput {
        requireNonNull(workflowId, "workflowId");
        agentPrivileges = ListUtils.copy(agentPrivileges);
        preApprovedAgentPrivileges = ListUtils.copy(preApprovedAgentPrivileges);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("workflowId", workflowId)
                .value("agentPrivileges", agentPrivileges)
                .value("preApprovedAgentPrivileges", preApprovedAgentPrivileges)
                .build();
    }
}
