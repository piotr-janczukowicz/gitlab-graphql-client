package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilterBuilder {

    private Double quantile;

    private GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilterBuilder() {}

    public static GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilterBuilder builder() {
        return new GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilterBuilder();
    }

    public static GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilterBuilder builder(final GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilter from) {
        return new GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilter build() {
        return new GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilter(quantile);
    }
}
