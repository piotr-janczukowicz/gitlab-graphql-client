package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationOrder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationScopeAggregatedFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationScopeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDoraMetricsAggregationScopeSelectorImpl implements GitLabDoraMetricsAggregationScopeSelector {

    private final Cursor cursor;

    GitLabDoraMetricsAggregationScopeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aggregated(
            final Paging paging,
            final GitLabDoraMetricsAggregationScopeAggregatedFilter filter,
            final Function<GitLabDoraMetricsAggregationResponseSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "aggregated",
                child -> selection.apply(new GitLabDoraMetricsAggregationResponseSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "[AggregationOrder!]", filter.orderBy(), GitLabAggregationOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aggregated(
            final Paging paging, final Function<GitLabDoraMetricsAggregationResponseSelector, R> selection) {
        return aggregated(
                paging,
                GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder.builder()
                        .build(),
                selection);
    }
}
