package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder {

    private String workflowDefinition;
    private GitLabAiGovernanceAgentClass agentClass;
    private Instant workflowCreatedAfter;
    private Instant workflowCreatedBefore;
    private GitLabDuoWorkflowSessionArtifactNegatedFilterInput not;
    private String workflowId;
    private String triggeredByUserId;
    private String projectPath;

    private GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder() {}

    public static GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder builder() {
        return new GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder();
    }

    public static GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder builder(final GitLabGroupDuoWorkflowSessionArtifactsFilter from) {
        return new GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder()
                .workflowDefinition(from.workflowDefinition())
                .agentClass(from.agentClass())
                .workflowCreatedAfter(from.workflowCreatedAfter())
                .workflowCreatedBefore(from.workflowCreatedBefore())
                .not(from.not())
                .workflowId(from.workflowId())
                .triggeredByUserId(from.triggeredByUserId())
                .projectPath(from.projectPath());
    }

    public GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder workflowDefinition(final String workflowDefinition) {
        this.workflowDefinition = workflowDefinition;
        return this;
    }

    public GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder agentClass(final GitLabAiGovernanceAgentClass agentClass) {
        this.agentClass = agentClass;
        return this;
    }

    public GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder workflowCreatedAfter(final Instant workflowCreatedAfter) {
        this.workflowCreatedAfter = workflowCreatedAfter;
        return this;
    }

    public GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder workflowCreatedBefore(final Instant workflowCreatedBefore) {
        this.workflowCreatedBefore = workflowCreatedBefore;
        return this;
    }

    public GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder not(final GitLabDuoWorkflowSessionArtifactNegatedFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder workflowId(final String workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder triggeredByUserId(final String triggeredByUserId) {
        this.triggeredByUserId = triggeredByUserId;
        return this;
    }

    public GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabGroupDuoWorkflowSessionArtifactsFilter build() {
        return new GitLabGroupDuoWorkflowSessionArtifactsFilter(workflowDefinition, agentClass, workflowCreatedAfter, workflowCreatedBefore, not, workflowId, triggeredByUserId, projectPath);
    }
}
