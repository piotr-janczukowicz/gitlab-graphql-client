package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilterBuilder {

    private Double quantile;

    private GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilterBuilder() {}

    public static GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilterBuilder builder() {
        return new GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilterBuilder();
    }

    public static GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilterBuilder builder(final GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilter from) {
        return new GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilter build() {
        return new GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilter(quantile);
    }
}
