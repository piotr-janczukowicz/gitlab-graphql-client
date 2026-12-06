package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationOrder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationScopeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoCodeSuggestionsAggregationScopeSelectorImpl
        implements GitLabDuoCodeSuggestionsAggregationScopeSelector {

    private final Cursor cursor;

    GitLabDuoCodeSuggestionsAggregationScopeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aggregated(
            final Paging paging,
            final GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilter filter,
            final Function<GitLabDuoCodeSuggestionsAggregationResponseSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "aggregated",
                child -> selection.apply(new GitLabDuoCodeSuggestionsAggregationResponseSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "[AggregationOrder!]", filter.orderBy(), GitLabAggregationOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aggregated(
            final Paging paging, final Function<GitLabDuoCodeSuggestionsAggregationResponseSelector, R> selection) {
        return aggregated(
                paging,
                GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilterBuilder.builder()
                        .build(),
                selection);
    }
}
