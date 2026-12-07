package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoCodeSuggestionsAggregationResponseSelector {

    @Nullable Double acceptanceRate();

    @Nullable Integer acceptedCount();

    <R extends @Nullable Object> @Nullable R dimensions(
            Function<GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelector, R> selection);

    @Nullable Integer rejectedCount();

    @Nullable Integer shownCount();

    @Nullable Integer suggestionSizeSum(GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilter filter);

    @Nullable Integer suggestionSizeSum();

    @Nullable Integer totalCount();

    @Nullable Integer usersCount();
}
