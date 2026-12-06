package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.math.BigInteger;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiDuoWorkflowCreateInput(
        @Nullable String clientMutationId,
        @Nullable String projectId,
        @Nullable String namespaceId,
        @Nullable String goal,
        @Nullable List<Integer> agentPrivileges,
        @Nullable List<Integer> preApprovedAgentPrivileges,
        @Nullable String workflowDefinition,
        @Nullable Boolean allowAgentToRequestUser,
        @Nullable GitLabWorkflowEnvironment environment,
        @Nullable String aiCatalogItemVersionId,
        @Nullable BigInteger issueId,
        @Nullable BigInteger mergeRequestId,
        @Nullable Boolean webSearchEnabled,
        @Nullable GitLabDuoWorkflowSourceType source) {
    public GitLabAiDuoWorkflowCreateInput {
        agentPrivileges = ListUtils.copy(agentPrivileges);
        preApprovedAgentPrivileges = ListUtils.copy(preApprovedAgentPrivileges);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("namespaceId", namespaceId)
                .value("goal", goal)
                .value("agentPrivileges", agentPrivileges)
                .value("preApprovedAgentPrivileges", preApprovedAgentPrivileges)
                .value("workflowDefinition", workflowDefinition)
                .value("allowAgentToRequestUser", allowAgentToRequestUser)
                .value("environment", environment, GitLabWorkflowEnvironment::value)
                .value("aiCatalogItemVersionId", aiCatalogItemVersionId)
                .value("issueId", issueId, Object::toString)
                .value("mergeRequestId", mergeRequestId, Object::toString)
                .value("webSearchEnabled", webSearchEnabled)
                .value("source", source, GitLabDuoWorkflowSourceType::value)
                .build();
    }
}
