package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder {

    private List<String> status;

    private GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder() {}

    public static GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder builder() {
        return new GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder();
    }

    public static GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder builder(final GitLabPipelinesAggregationResponseOutcomeRateFilter from) {
        return new GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder()
                .status(from.status());
    }

    public GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder status(final List<String> status) {
        this.status = status;
        return this;
    }

    public GitLabPipelinesAggregationResponseOutcomeRateFilter build() {
        return new GitLabPipelinesAggregationResponseOutcomeRateFilter(status);
    }
}
