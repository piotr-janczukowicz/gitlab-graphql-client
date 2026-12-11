package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupAiGovernanceSessionsFilterBuilder {

    private String id;
    private String flowType;
    private GitLabAiGovernanceAgentClass agentClass;
    private String agentType;
    private Instant sessionStartedAfter;
    private Instant sessionStartedBefore;
    private String triggeredByUserId;
    private String toolName;
    private GitLabAiGovernanceToolRisk toolRisk;
    private GitLabAiGovernanceSessionTriggerEventType triggerEventType;
    private Boolean hasViolation;
    private GitLabAiGovernanceSessionNegatedFilterInput not;
    private String projectPath;

    private GitLabGroupAiGovernanceSessionsFilterBuilder() {}

    public static GitLabGroupAiGovernanceSessionsFilterBuilder builder() {
        return new GitLabGroupAiGovernanceSessionsFilterBuilder();
    }

    public static GitLabGroupAiGovernanceSessionsFilterBuilder builder(final GitLabGroupAiGovernanceSessionsFilter from) {
        return new GitLabGroupAiGovernanceSessionsFilterBuilder()
                .id(from.id())
                .flowType(from.flowType())
                .agentClass(from.agentClass())
                .agentType(from.agentType())
                .sessionStartedAfter(from.sessionStartedAfter())
                .sessionStartedBefore(from.sessionStartedBefore())
                .triggeredByUserId(from.triggeredByUserId())
                .toolName(from.toolName())
                .toolRisk(from.toolRisk())
                .triggerEventType(from.triggerEventType())
                .hasViolation(from.hasViolation())
                .not(from.not())
                .projectPath(from.projectPath());
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder flowType(final String flowType) {
        this.flowType = flowType;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder agentClass(final GitLabAiGovernanceAgentClass agentClass) {
        this.agentClass = agentClass;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder agentType(final String agentType) {
        this.agentType = agentType;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder sessionStartedAfter(final Instant sessionStartedAfter) {
        this.sessionStartedAfter = sessionStartedAfter;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder sessionStartedBefore(final Instant sessionStartedBefore) {
        this.sessionStartedBefore = sessionStartedBefore;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder triggeredByUserId(final String triggeredByUserId) {
        this.triggeredByUserId = triggeredByUserId;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder toolName(final String toolName) {
        this.toolName = toolName;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder toolRisk(final GitLabAiGovernanceToolRisk toolRisk) {
        this.toolRisk = toolRisk;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder triggerEventType(final GitLabAiGovernanceSessionTriggerEventType triggerEventType) {
        this.triggerEventType = triggerEventType;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder hasViolation(final Boolean hasViolation) {
        this.hasViolation = hasViolation;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder not(final GitLabAiGovernanceSessionNegatedFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilterBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabGroupAiGovernanceSessionsFilter build() {
        return new GitLabGroupAiGovernanceSessionsFilter(id, flowType, agentClass, agentType, sessionStartedAfter, sessionStartedBefore, triggeredByUserId, toolName, toolRisk, triggerEventType, hasViolation, not, projectPath);
    }
}
