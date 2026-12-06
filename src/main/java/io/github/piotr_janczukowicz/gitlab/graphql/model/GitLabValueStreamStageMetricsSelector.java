package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabValueStreamStageMetricsSelector {

    <R extends @Nullable Object> @Nullable R average(Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    <R extends @Nullable Object> @Nullable R count(Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> items(
            Paging paging,
            GitLabValueStreamStageMetricsItemsFilter filter,
            Function<GitLabValueStreamStageItemsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> items(
            Paging paging, Function<GitLabValueStreamStageItemsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R median(Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R series(Function<GitLabValueStreamStageSeriesSelector, R> selection);
}
