package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabPipelinesAggregationResponseSelector {

    <R extends @Nullable Object> @Nullable R dimensions(
            Function<GitLabPipelinesAggregationResponseDimensionsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R duration(
            Function<GitLabPipelinesAggregationResponseDurationMetricsSelector, R> selection);

    @Nullable Double durationQuantile(GitLabPipelinesAggregationResponseDurationQuantileFilter filter);

    @Nullable Double durationQuantile();

    @Nullable Double outcomeRate(GitLabPipelinesAggregationResponseOutcomeRateFilter filter);

    @Nullable Double outcomeRate();

    @Nullable Double sourceRate(GitLabPipelinesAggregationResponseSourceRateFilter filter);

    @Nullable Double sourceRate();

    @Nullable Integer totalCount(GitLabPipelinesAggregationResponseTotalCountFilter filter);

    @Nullable Integer totalCount();
}
