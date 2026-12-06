package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabGroupIterationsFilter(
        @Nullable GitLabTimeframe timeframe,
        @Nullable GitLabIterationState state,
        @Deprecated(since = "15.4") @Nullable String title,
        @Nullable String search,
        @Nullable List<GitLabIterationSearchableField> in,
        @Nullable String id,
        @Nullable String iid,
        @Nullable Boolean includeAncestors,
        @Nullable Boolean includeDescendants,
        @Nullable List<String> iterationCadenceIds,
        @Nullable GitLabIterationSort sort) {
    public GitLabGroupIterationsFilter {
        in = ListUtils.copy(in);
        iterationCadenceIds = ListUtils.copy(iterationCadenceIds);
    }
}
