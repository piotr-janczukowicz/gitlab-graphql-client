package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder {

    private Double quantile;

    private GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder() {}

    public static GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder builder() {
        return new GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder();
    }

    public static GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder builder(final GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilter from) {
        return new GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilter build() {
        return new GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilter(quantile);
    }
}
