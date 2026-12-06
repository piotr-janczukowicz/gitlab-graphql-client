package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder {

    private Double quantile;

    private GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder() {}

    public static GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder builder() {
        return new GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder();
    }

    public static GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder builder(final GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilter from) {
        return new GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilter build() {
        return new GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilter(quantile);
    }
}
