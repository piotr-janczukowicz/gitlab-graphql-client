package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoCodeSuggestionsAggregationResponseSelectorImpl
        implements GitLabDuoCodeSuggestionsAggregationResponseSelector {

    private final Cursor cursor;

    GitLabDuoCodeSuggestionsAggregationResponseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double acceptanceRate() {
        return cursor.scalar("acceptanceRate", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer acceptedCount() {
        return cursor.scalar("acceptedCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dimensions(
            final Function<GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelector, R> selection) {
        return cursor.object(
                "dimensions",
                child -> selection.apply(new GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer rejectedCount() {
        return cursor.scalar("rejectedCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer shownCount() {
        return cursor.scalar("shownCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer suggestionSizeSum(
            final GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("suggestionSizeSum", LeafType.INT, Argument.of("status", "[String!]", filter.status()));
    }

    @Override
    public @Nullable Integer suggestionSizeSum() {
        return suggestionSizeSum(GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Integer totalCount() {
        return cursor.scalar("totalCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer usersCount() {
        return cursor.scalar("usersCount", LeafType.INT);
    }
}
