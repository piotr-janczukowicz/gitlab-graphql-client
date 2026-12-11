package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGroupAiGovernanceSessionsFilter(
        @Nullable String id,
        @Nullable String flowType,
        @Nullable GitLabAiGovernanceAgentClass agentClass,
        @Nullable String agentType,
        @Nullable Instant sessionStartedAfter,
        @Nullable Instant sessionStartedBefore,
        @Nullable String triggeredByUserId,
        @Nullable String toolName,
        @Experimental @Nullable GitLabAiGovernanceToolRisk toolRisk,
        @Nullable GitLabAiGovernanceSessionTriggerEventType triggerEventType,
        @Experimental @Nullable Boolean hasViolation,
        @Nullable GitLabAiGovernanceSessionNegatedFilterInput not,
        @Nullable String projectPath) {}
