package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationOrder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionsAggregationScopeAggregatedFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionsAggregationScopeAggregatedFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionsAggregationScopeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContributionsAggregationScopeSelectorImpl implements GitLabContributionsAggregationScopeSelector {

    private final Cursor cursor;

    GitLabContributionsAggregationScopeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aggregated(
            final Paging paging,
            final GitLabContributionsAggregationScopeAggregatedFilter filter,
            final Function<GitLabContributionsAggregationResponseSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "aggregated",
                child -> selection.apply(new GitLabContributionsAggregationResponseSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "[AggregationOrder!]", filter.orderBy(), GitLabAggregationOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aggregated(
            final Paging paging, final Function<GitLabContributionsAggregationResponseSelector, R> selection) {
        return aggregated(
                paging,
                GitLabContributionsAggregationScopeAggregatedFilterBuilder.builder()
                        .build(),
                selection);
    }
}
