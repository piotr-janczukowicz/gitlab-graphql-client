package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAnalyticsDuoToolCallsFilter(
        @Nullable GitLabAggregationScopeInput descendantsScope,
        @Nullable List<String> toolName,
        @Nullable List<String> toolNameNot,
        @Nullable List<String> event,
        @Nullable List<String> toolAccess,
        @Nullable List<String> toolAccessNot,
        @Nullable List<String> flowType,
        @Nullable List<String> flowTypeNot,
        @Nullable List<String> userId,
        @Nullable List<String> userIdNot,
        @Nullable List<String> groupId,
        @Nullable Instant timestampFrom,
        @Nullable Instant timestampTo) {
    public GitLabAnalyticsDuoToolCallsFilter {
        toolName = ListUtils.copy(toolName);
        toolNameNot = ListUtils.copy(toolNameNot);
        event = ListUtils.copy(event);
        toolAccess = ListUtils.copy(toolAccess);
        toolAccessNot = ListUtils.copy(toolAccessNot);
        flowType = ListUtils.copy(flowType);
        flowTypeNot = ListUtils.copy(flowTypeNot);
        userId = ListUtils.copy(userId);
        userIdNot = ListUtils.copy(userIdNot);
        groupId = ListUtils.copy(groupId);
    }
}
