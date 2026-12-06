package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterBuilder {

    private Double quantile;

    private GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterBuilder() {}

    public static GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterBuilder builder() {
        return new GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterBuilder();
    }

    public static GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterBuilder builder(final GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilter from) {
        return new GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilter build() {
        return new GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilter(quantile);
    }
}
