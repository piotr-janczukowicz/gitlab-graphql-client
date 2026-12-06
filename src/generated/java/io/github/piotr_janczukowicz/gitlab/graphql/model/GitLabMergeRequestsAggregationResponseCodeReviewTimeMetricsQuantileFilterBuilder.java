package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilterBuilder {

    private Double quantile;

    private GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilterBuilder() {}

    public static GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilterBuilder builder() {
        return new GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilterBuilder();
    }

    public static GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilterBuilder builder(final GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilter from) {
        return new GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilter build() {
        return new GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilter(quantile);
    }
}
