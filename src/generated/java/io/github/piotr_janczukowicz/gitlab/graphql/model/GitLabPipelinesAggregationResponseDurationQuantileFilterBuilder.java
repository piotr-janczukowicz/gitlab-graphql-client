package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder {

    private Double quantile;

    private GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder() {}

    public static GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder builder() {
        return new GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder();
    }

    public static GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder builder(final GitLabPipelinesAggregationResponseDurationQuantileFilter from) {
        return new GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabPipelinesAggregationResponseDurationQuantileFilter build() {
        return new GitLabPipelinesAggregationResponseDurationQuantileFilter(quantile);
    }
}
