package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAnalyticsAgentPlatformSessionsFilter(
        @Nullable GitLabAggregationScopeInput descendantsScope,
        @Nullable List<String> userId,
        @Nullable List<String> userIdNot,
        @Nullable List<String> flowType,
        @Nullable List<String> flowTypeNot,
        @Nullable List<String> projectId,
        @Nullable List<String> projectIdNot,
        @Nullable Instant createdEventAtFrom,
        @Nullable Instant createdEventAtTo) {
    public GitLabAnalyticsAgentPlatformSessionsFilter {
        userId = ListUtils.copy(userId);
        userIdNot = ListUtils.copy(userIdNot);
        flowType = ListUtils.copy(flowType);
        flowTypeNot = ListUtils.copy(flowTypeNot);
        projectId = ListUtils.copy(projectId);
        projectIdNot = ListUtils.copy(projectIdNot);
    }
}
