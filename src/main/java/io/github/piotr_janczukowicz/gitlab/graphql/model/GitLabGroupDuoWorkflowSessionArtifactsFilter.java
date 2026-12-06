package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGroupDuoWorkflowSessionArtifactsFilter(
        @Nullable String workflowDefinition,
        @Nullable GitLabAiGovernanceAgentClass agentClass,
        @Nullable Instant workflowCreatedAfter,
        @Nullable Instant workflowCreatedBefore,
        @Nullable GitLabDuoWorkflowSessionArtifactNegatedFilterInput not,
        @Nullable String workflowId,
        @Nullable String triggeredByUserId,
        @Nullable String projectPath) {}
