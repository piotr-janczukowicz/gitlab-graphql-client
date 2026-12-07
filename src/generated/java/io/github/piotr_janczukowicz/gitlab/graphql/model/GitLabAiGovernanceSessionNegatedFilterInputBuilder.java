package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiGovernanceSessionNegatedFilterInputBuilder {

    private String flowType;
    private String projectPath;
    private String triggeredByUserId;
    private GitLabAiGovernanceSessionTriggerEventType triggerEventType;

    private GitLabAiGovernanceSessionNegatedFilterInputBuilder() {}

    public static GitLabAiGovernanceSessionNegatedFilterInputBuilder builder() {
        return new GitLabAiGovernanceSessionNegatedFilterInputBuilder();
    }

    public static GitLabAiGovernanceSessionNegatedFilterInputBuilder builder(final GitLabAiGovernanceSessionNegatedFilterInput from) {
        return new GitLabAiGovernanceSessionNegatedFilterInputBuilder()
                .flowType(from.flowType())
                .projectPath(from.projectPath())
                .triggeredByUserId(from.triggeredByUserId())
                .triggerEventType(from.triggerEventType());
    }

    public GitLabAiGovernanceSessionNegatedFilterInputBuilder flowType(final String flowType) {
        this.flowType = flowType;
        return this;
    }

    public GitLabAiGovernanceSessionNegatedFilterInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAiGovernanceSessionNegatedFilterInputBuilder triggeredByUserId(final String triggeredByUserId) {
        this.triggeredByUserId = triggeredByUserId;
        return this;
    }

    public GitLabAiGovernanceSessionNegatedFilterInputBuilder triggerEventType(final GitLabAiGovernanceSessionTriggerEventType triggerEventType) {
        this.triggerEventType = triggerEventType;
        return this;
    }

    public GitLabAiGovernanceSessionNegatedFilterInput build() {
        return new GitLabAiGovernanceSessionNegatedFilterInput(flowType, projectPath, triggeredByUserId, triggerEventType);
    }
}
