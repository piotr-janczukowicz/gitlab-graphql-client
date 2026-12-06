package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterBuilder {

    private Double quantile;

    private GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterBuilder() {}

    public static GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterBuilder builder() {
        return new GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterBuilder();
    }

    public static GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterBuilder builder(final GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilter from) {
        return new GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilter build() {
        return new GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilter(quantile);
    }
}
