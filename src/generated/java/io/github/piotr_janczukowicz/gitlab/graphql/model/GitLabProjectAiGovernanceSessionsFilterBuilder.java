package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectAiGovernanceSessionsFilterBuilder {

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

    private GitLabProjectAiGovernanceSessionsFilterBuilder() {}

    public static GitLabProjectAiGovernanceSessionsFilterBuilder builder() {
        return new GitLabProjectAiGovernanceSessionsFilterBuilder();
    }

    public static GitLabProjectAiGovernanceSessionsFilterBuilder builder(final GitLabProjectAiGovernanceSessionsFilter from) {
        return new GitLabProjectAiGovernanceSessionsFilterBuilder()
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
                .not(from.not());
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder flowType(final String flowType) {
        this.flowType = flowType;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder agentClass(final GitLabAiGovernanceAgentClass agentClass) {
        this.agentClass = agentClass;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder agentType(final String agentType) {
        this.agentType = agentType;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder sessionStartedAfter(final Instant sessionStartedAfter) {
        this.sessionStartedAfter = sessionStartedAfter;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder sessionStartedBefore(final Instant sessionStartedBefore) {
        this.sessionStartedBefore = sessionStartedBefore;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder triggeredByUserId(final String triggeredByUserId) {
        this.triggeredByUserId = triggeredByUserId;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder toolName(final String toolName) {
        this.toolName = toolName;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder toolRisk(final GitLabAiGovernanceToolRisk toolRisk) {
        this.toolRisk = toolRisk;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder triggerEventType(final GitLabAiGovernanceSessionTriggerEventType triggerEventType) {
        this.triggerEventType = triggerEventType;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder hasViolation(final Boolean hasViolation) {
        this.hasViolation = hasViolation;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilterBuilder not(final GitLabAiGovernanceSessionNegatedFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabProjectAiGovernanceSessionsFilter build() {
        return new GitLabProjectAiGovernanceSessionsFilter(id, flowType, agentClass, agentType, sessionStartedAfter, sessionStartedBefore, triggeredByUserId, toolName, toolRisk, triggerEventType, hasViolation, not);
    }
}
