package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.math.BigInteger;
import java.util.List;

@Generated
public final class GitLabAiDuoWorkflowCreateInputBuilder {

    private String clientMutationId;
    private String projectId;
    private String namespaceId;
    private String goal;
    private List<Integer> agentPrivileges;
    private List<Integer> preApprovedAgentPrivileges;
    private String workflowDefinition;
    private Boolean allowAgentToRequestUser;
    private GitLabWorkflowEnvironment environment;
    private String aiCatalogItemVersionId;
    private BigInteger issueId;
    private BigInteger mergeRequestId;
    private Boolean webSearchEnabled;
    private GitLabDuoWorkflowSourceType source;

    private GitLabAiDuoWorkflowCreateInputBuilder() {}

    public static GitLabAiDuoWorkflowCreateInputBuilder builder() {
        return new GitLabAiDuoWorkflowCreateInputBuilder();
    }

    public static GitLabAiDuoWorkflowCreateInputBuilder builder(final GitLabAiDuoWorkflowCreateInput from) {
        return new GitLabAiDuoWorkflowCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .namespaceId(from.namespaceId())
                .goal(from.goal())
                .agentPrivileges(from.agentPrivileges())
                .preApprovedAgentPrivileges(from.preApprovedAgentPrivileges())
                .workflowDefinition(from.workflowDefinition())
                .allowAgentToRequestUser(from.allowAgentToRequestUser())
                .environment(from.environment())
                .aiCatalogItemVersionId(from.aiCatalogItemVersionId())
                .issueId(from.issueId())
                .mergeRequestId(from.mergeRequestId())
                .webSearchEnabled(from.webSearchEnabled())
                .source(from.source());
    }

    public GitLabAiDuoWorkflowCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder goal(final String goal) {
        this.goal = goal;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder agentPrivileges(final List<Integer> agentPrivileges) {
        this.agentPrivileges = agentPrivileges;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder preApprovedAgentPrivileges(final List<Integer> preApprovedAgentPrivileges) {
        this.preApprovedAgentPrivileges = preApprovedAgentPrivileges;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder workflowDefinition(final String workflowDefinition) {
        this.workflowDefinition = workflowDefinition;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder allowAgentToRequestUser(final Boolean allowAgentToRequestUser) {
        this.allowAgentToRequestUser = allowAgentToRequestUser;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder environment(final GitLabWorkflowEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder aiCatalogItemVersionId(final String aiCatalogItemVersionId) {
        this.aiCatalogItemVersionId = aiCatalogItemVersionId;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder issueId(final BigInteger issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder mergeRequestId(final BigInteger mergeRequestId) {
        this.mergeRequestId = mergeRequestId;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder webSearchEnabled(final Boolean webSearchEnabled) {
        this.webSearchEnabled = webSearchEnabled;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInputBuilder source(final GitLabDuoWorkflowSourceType source) {
        this.source = source;
        return this;
    }

    public GitLabAiDuoWorkflowCreateInput build() {
        return new GitLabAiDuoWorkflowCreateInput(clientMutationId, projectId, namespaceId, goal, agentPrivileges, preApprovedAgentPrivileges, workflowDefinition, allowAgentToRequestUser, environment, aiCatalogItemVersionId, issueId, mergeRequestId, webSearchEnabled, source);
    }
}
