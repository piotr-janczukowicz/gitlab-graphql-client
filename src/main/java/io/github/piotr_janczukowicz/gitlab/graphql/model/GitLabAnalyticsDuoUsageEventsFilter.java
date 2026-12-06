package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAnalyticsDuoUsageEventsFilter(
        @Nullable GitLabAggregationScopeInput descendantsScope,
        @Nullable List<String> userId,
        @Nullable List<String> userIdNot,
        @Nullable List<String> groupId,
        @Nullable List<String> event,
        @Nullable List<String> eventNot,
        @Nullable List<String> feature,
        @Nullable List<String> featureNot,
        @Nullable List<String> flowType,
        @Nullable List<String> flowTypeNot,
        @Nullable Instant timestampFrom,
        @Nullable Instant timestampTo) {
    public GitLabAnalyticsDuoUsageEventsFilter {
        userId = ListUtils.copy(userId);
        userIdNot = ListUtils.copy(userIdNot);
        groupId = ListUtils.copy(groupId);
        event = ListUtils.copy(event);
        eventNot = ListUtils.copy(eventNot);
        feature = ListUtils.copy(feature);
        featureNot = ListUtils.copy(featureNot);
        flowType = ListUtils.copy(flowType);
        flowTypeNot = ListUtils.copy(flowTypeNot);
    }
}
