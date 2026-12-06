package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder {

    private String workflowDefinition;
    private String projectPath;
    private String triggeredByUserId;

    private GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder() {}

    public static GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder builder() {
        return new GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder();
    }

    public static GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder builder(final GitLabDuoWorkflowSessionArtifactNegatedFilterInput from) {
        return new GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder()
                .workflowDefinition(from.workflowDefinition())
                .projectPath(from.projectPath())
                .triggeredByUserId(from.triggeredByUserId());
    }

    public GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder workflowDefinition(final String workflowDefinition) {
        this.workflowDefinition = workflowDefinition;
        return this;
    }

    public GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder triggeredByUserId(final String triggeredByUserId) {
        this.triggeredByUserId = triggeredByUserId;
        return this;
    }

    public GitLabDuoWorkflowSessionArtifactNegatedFilterInput build() {
        return new GitLabDuoWorkflowSessionArtifactNegatedFilterInput(workflowDefinition, projectPath, triggeredByUserId);
    }
}
