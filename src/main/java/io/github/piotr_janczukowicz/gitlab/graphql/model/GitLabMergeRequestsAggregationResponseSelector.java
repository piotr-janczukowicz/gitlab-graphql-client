package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMergeRequestsAggregationResponseSelector {

    @Nullable Double acceptanceRate();

    @Nullable Integer authorsCount();

    <R extends @Nullable Object> @Nullable R codeReviewTime(
            Function<GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dimensions(
            Function<GitLabMergeRequestsAggregationResponseDimensionsSelector, R> selection);

    @Nullable Double mergedPerAuthorRatio();

    @Nullable Integer throughputCount();

    <R extends @Nullable Object> @Nullable R timeToFirstReview(
            Function<GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R timeToMerge(
            Function<GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelector, R> selection);

    @Nullable Double timeToMergeQuantile(GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilter filter);

    @Nullable Double timeToMergeQuantile();

    @Nullable Integer totalCount();
}
