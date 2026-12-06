package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder {

    private String workflowDefinition;
    private GitLabAiGovernanceAgentClass agentClass;
    private Instant workflowCreatedAfter;
    private Instant workflowCreatedBefore;
    private GitLabDuoWorkflowSessionArtifactNegatedFilterInput not;
    private String workflowId;
    private String triggeredByUserId;

    private GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder() {}

    public static GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder builder() {
        return new GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder();
    }

    public static GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder builder(final GitLabProjectDuoWorkflowSessionArtifactsFilter from) {
        return new GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder()
                .workflowDefinition(from.workflowDefinition())
                .agentClass(from.agentClass())
                .workflowCreatedAfter(from.workflowCreatedAfter())
                .workflowCreatedBefore(from.workflowCreatedBefore())
                .not(from.not())
                .workflowId(from.workflowId())
                .triggeredByUserId(from.triggeredByUserId());
    }

    public GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder workflowDefinition(final String workflowDefinition) {
        this.workflowDefinition = workflowDefinition;
        return this;
    }

    public GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder agentClass(final GitLabAiGovernanceAgentClass agentClass) {
        this.agentClass = agentClass;
        return this;
    }

    public GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder workflowCreatedAfter(final Instant workflowCreatedAfter) {
        this.workflowCreatedAfter = workflowCreatedAfter;
        return this;
    }

    public GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder workflowCreatedBefore(final Instant workflowCreatedBefore) {
        this.workflowCreatedBefore = workflowCreatedBefore;
        return this;
    }

    public GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder not(final GitLabDuoWorkflowSessionArtifactNegatedFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder workflowId(final String workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder triggeredByUserId(final String triggeredByUserId) {
        this.triggeredByUserId = triggeredByUserId;
        return this;
    }

    public GitLabProjectDuoWorkflowSessionArtifactsFilter build() {
        return new GitLabProjectDuoWorkflowSessionArtifactsFilter(workflowDefinition, agentClass, workflowCreatedAfter, workflowCreatedBefore, not, workflowId, triggeredByUserId);
    }
}
