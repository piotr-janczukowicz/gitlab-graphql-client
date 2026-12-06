package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilterBuilder {

    private Double quantile;

    private GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilterBuilder() {}

    public static GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilterBuilder builder() {
        return new GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilterBuilder();
    }

    public static GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilterBuilder builder(final GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilter from) {
        return new GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilter build() {
        return new GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilter(quantile);
    }
}
