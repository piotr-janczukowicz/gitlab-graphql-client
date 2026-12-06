package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDeploymentsAggregationScopeSelector {

    <R extends @Nullable Object> Connection<R> aggregated(
            Paging paging,
            GitLabDeploymentsAggregationScopeAggregatedFilter filter,
            Function<GitLabDeploymentsAggregationResponseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> aggregated(
            Paging paging, Function<GitLabDeploymentsAggregationResponseSelector, R> selection);
}
