package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterBuilder {

    private Double quantile;

    private GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterBuilder() {}

    public static GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterBuilder builder() {
        return new GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterBuilder();
    }

    public static GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterBuilder builder(final GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilter from) {
        return new GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilter build() {
        return new GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilter(quantile);
    }
}
