package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterBuilder {

    private Double quantile;

    private GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterBuilder() {}

    public static GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterBuilder builder() {
        return new GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterBuilder();
    }

    public static GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterBuilder builder(final GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilter from) {
        return new GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilter build() {
        return new GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilter(quantile);
    }
}
