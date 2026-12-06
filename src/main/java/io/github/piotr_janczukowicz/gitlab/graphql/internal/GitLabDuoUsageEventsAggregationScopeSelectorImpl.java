package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationOrder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationScopeAggregatedFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationScopeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoUsageEventsAggregationScopeSelectorImpl implements GitLabDuoUsageEventsAggregationScopeSelector {

    private final Cursor cursor;

    GitLabDuoUsageEventsAggregationScopeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aggregated(
            final Paging paging,
            final GitLabDuoUsageEventsAggregationScopeAggregatedFilter filter,
            final Function<GitLabDuoUsageEventsAggregationResponseSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "aggregated",
                child -> selection.apply(new GitLabDuoUsageEventsAggregationResponseSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "[AggregationOrder!]", filter.orderBy(), GitLabAggregationOrder::toVariable),
                Argument.of("featuresCountFrom", "Int", filter.featuresCountFrom()),
                Argument.of("featuresCountTo", "Int", filter.featuresCountTo()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aggregated(
            final Paging paging, final Function<GitLabDuoUsageEventsAggregationResponseSelector, R> selection) {
        return aggregated(
                paging,
                GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder.builder()
                        .build(),
                selection);
    }
}
