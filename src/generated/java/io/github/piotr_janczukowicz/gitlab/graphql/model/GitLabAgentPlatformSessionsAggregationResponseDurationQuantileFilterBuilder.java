package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder {

    private Double quantile;

    private GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder() {}

    public static GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder builder() {
        return new GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder();
    }

    public static GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder builder(final GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilter from) {
        return new GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilter build() {
        return new GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilter(quantile);
    }
}
