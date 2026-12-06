package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAnalyticsPipelinesFilter(
        @Nullable GitLabAggregationScopeInput descendantsScope,
        @Nullable List<String> status,
        @Nullable List<String> statusNot,
        @Nullable List<String> source,
        @Nullable List<String> sourceNot,
        @Nullable List<String> ref,
        @Nullable List<String> refNot,
        @Nullable List<String> userId,
        @Nullable List<String> userIdNot,
        @Nullable Instant startedAtFrom,
        @Nullable Instant startedAtTo,
        @Nullable Instant finishedAtFrom,
        @Nullable Instant finishedAtTo) {
    public GitLabAnalyticsPipelinesFilter {
        status = ListUtils.copy(status);
        statusNot = ListUtils.copy(statusNot);
        source = ListUtils.copy(source);
        sourceNot = ListUtils.copy(sourceNot);
        ref = ListUtils.copy(ref);
        refNot = ListUtils.copy(refNot);
        userId = ListUtils.copy(userId);
        userIdNot = ListUtils.copy(userIdNot);
    }
}
