package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAnalyticsMergeRequestsFilter(
        @Nullable GitLabAggregationScopeInput descendantsScope,
        @Nullable List<String> targetBranch,
        @Nullable List<String> targetBranchNot,
        @Nullable List<String> stateId,
        @Nullable List<String> stateIdNot,
        @Nullable List<String> authorId,
        @Nullable List<String> authorIdNot,
        @Nullable List<Boolean> createdByDuo,
        @Nullable List<Boolean> authorHuman,
        @Nullable Instant createdAtFrom,
        @Nullable Instant createdAtTo,
        @Nullable Instant metricMergedAtFrom,
        @Nullable Instant metricMergedAtTo) {
    public GitLabAnalyticsMergeRequestsFilter {
        targetBranch = ListUtils.copy(targetBranch);
        targetBranchNot = ListUtils.copy(targetBranchNot);
        stateId = ListUtils.copy(stateId);
        stateIdNot = ListUtils.copy(stateIdNot);
        authorId = ListUtils.copy(authorId);
        authorIdNot = ListUtils.copy(authorIdNot);
        createdByDuo = ListUtils.copy(createdByDuo);
        authorHuman = ListUtils.copy(authorHuman);
    }
}
