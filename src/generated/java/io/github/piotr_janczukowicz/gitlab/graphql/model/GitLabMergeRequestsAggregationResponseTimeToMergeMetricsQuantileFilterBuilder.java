package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterBuilder {

    private Double quantile;

    private GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterBuilder() {}

    public static GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterBuilder builder() {
        return new GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterBuilder();
    }

    public static GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterBuilder builder(final GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilter from) {
        return new GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilter build() {
        return new GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilter(quantile);
    }
}
