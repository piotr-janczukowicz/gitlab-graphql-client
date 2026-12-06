package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilterBuilder {

    private Double quantile;

    private GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilterBuilder() {}

    public static GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilterBuilder builder() {
        return new GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilterBuilder();
    }

    public static GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilterBuilder builder(final GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilter from) {
        return new GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilter build() {
        return new GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilter(quantile);
    }
}
