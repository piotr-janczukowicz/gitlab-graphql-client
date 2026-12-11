package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder {

    private Double quantile;

    private GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder() {}

    public static GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder builder() {
        return new GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder();
    }

    public static GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder builder(final GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilter from) {
        return new GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilter build() {
        return new GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilter(quantile);
    }
}
