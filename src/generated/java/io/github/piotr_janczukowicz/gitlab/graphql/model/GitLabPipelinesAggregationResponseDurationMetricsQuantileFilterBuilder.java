package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelinesAggregationResponseDurationMetricsQuantileFilterBuilder {

    private Double quantile;

    private GitLabPipelinesAggregationResponseDurationMetricsQuantileFilterBuilder() {}

    public static GitLabPipelinesAggregationResponseDurationMetricsQuantileFilterBuilder builder() {
        return new GitLabPipelinesAggregationResponseDurationMetricsQuantileFilterBuilder();
    }

    public static GitLabPipelinesAggregationResponseDurationMetricsQuantileFilterBuilder builder(final GitLabPipelinesAggregationResponseDurationMetricsQuantileFilter from) {
        return new GitLabPipelinesAggregationResponseDurationMetricsQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabPipelinesAggregationResponseDurationMetricsQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabPipelinesAggregationResponseDurationMetricsQuantileFilter build() {
        return new GitLabPipelinesAggregationResponseDurationMetricsQuantileFilter(quantile);
    }
}
