package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder {

    private String clientMutationId;
    private String workflowId;
    private List<Integer> agentPrivileges;
    private List<Integer> preApprovedAgentPrivileges;

    private GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder() {}

    public static GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder builder() {
        return new GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder();
    }

    public static GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder builder(final GitLabUpdateDuoWorkflowAgentPrivilegesInput from) {
        return new GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .workflowId(from.workflowId())
                .agentPrivileges(from.agentPrivileges())
                .preApprovedAgentPrivileges(from.preApprovedAgentPrivileges());
    }

    public GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder workflowId(final String workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder agentPrivileges(final List<Integer> agentPrivileges) {
        this.agentPrivileges = agentPrivileges;
        return this;
    }

    public GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder preApprovedAgentPrivileges(final List<Integer> preApprovedAgentPrivileges) {
        this.preApprovedAgentPrivileges = preApprovedAgentPrivileges;
        return this;
    }

    public GitLabUpdateDuoWorkflowAgentPrivilegesInput build() {
        return new GitLabUpdateDuoWorkflowAgentPrivilegesInput(clientMutationId, workflowId, agentPrivileges, preApprovedAgentPrivileges);
    }
}
