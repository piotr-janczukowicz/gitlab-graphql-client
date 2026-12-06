package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAnalyticsDuoWorkflowsFilter(
        @Nullable GitLabAggregationScopeInput descendantsScope,
        @Nullable List<String> workflowDefinition,
        @Nullable List<String> workflowDefinitionNot,
        @Nullable List<String> status,
        @Nullable List<String> statusNot,
        @Nullable List<String> dropReason,
        @Nullable List<String> dropReasonNot,
        @Nullable List<String> sourceType,
        @Nullable List<String> sourceTypeNot,
        @Nullable List<String> projectId,
        @Nullable List<String> projectIdNot,
        @Nullable List<String> userId,
        @Nullable List<String> userIdNot,
        @Nullable List<String> modelUsed,
        @Nullable List<String> modelUsedNot,
        @Nullable List<String> groupId,
        @Nullable Instant createdAtFrom,
        @Nullable Instant createdAtTo,
        @Nullable Integer flowTypesUsedFrom,
        @Nullable Integer flowTypesUsedTo,
        @Nullable Integer activeDaysFrom,
        @Nullable Integer activeDaysTo) {
    public GitLabAnalyticsDuoWorkflowsFilter {
        workflowDefinition = ListUtils.copy(workflowDefinition);
        workflowDefinitionNot = ListUtils.copy(workflowDefinitionNot);
        status = ListUtils.copy(status);
        statusNot = ListUtils.copy(statusNot);
        dropReason = ListUtils.copy(dropReason);
        dropReasonNot = ListUtils.copy(dropReasonNot);
        sourceType = ListUtils.copy(sourceType);
        sourceTypeNot = ListUtils.copy(sourceTypeNot);
        projectId = ListUtils.copy(projectId);
        projectIdNot = ListUtils.copy(projectIdNot);
        userId = ListUtils.copy(userId);
        userIdNot = ListUtils.copy(userIdNot);
        modelUsed = ListUtils.copy(modelUsed);
        modelUsedNot = ListUtils.copy(modelUsedNot);
        groupId = ListUtils.copy(groupId);
    }
}
