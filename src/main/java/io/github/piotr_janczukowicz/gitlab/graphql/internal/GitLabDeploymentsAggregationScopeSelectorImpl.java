package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationOrder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationScopeAggregatedFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationScopeAggregatedFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationScopeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDeploymentsAggregationScopeSelectorImpl implements GitLabDeploymentsAggregationScopeSelector {

    private final Cursor cursor;

    GitLabDeploymentsAggregationScopeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aggregated(
            final Paging paging,
            final GitLabDeploymentsAggregationScopeAggregatedFilter filter,
            final Function<GitLabDeploymentsAggregationResponseSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "aggregated",
                child -> selection.apply(new GitLabDeploymentsAggregationResponseSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "[AggregationOrder!]", filter.orderBy(), GitLabAggregationOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aggregated(
            final Paging paging, final Function<GitLabDeploymentsAggregationResponseSelector, R> selection) {
        return aggregated(
                paging,
                GitLabDeploymentsAggregationScopeAggregatedFilterBuilder.builder()
                        .build(),
                selection);
    }
}
