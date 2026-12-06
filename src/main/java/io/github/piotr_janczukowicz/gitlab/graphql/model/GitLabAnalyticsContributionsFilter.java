package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAnalyticsContributionsFilter(
        @Nullable GitLabAggregationScopeInput descendantsScope,
        @Nullable List<String> authorId,
        @Nullable List<String> authorIdNot,
        @Nullable Instant createdAtFrom,
        @Nullable Instant createdAtTo) {
    public GitLabAnalyticsContributionsFilter {
        authorId = ListUtils.copy(authorId);
        authorIdNot = ListUtils.copy(authorIdNot);
    }
}
