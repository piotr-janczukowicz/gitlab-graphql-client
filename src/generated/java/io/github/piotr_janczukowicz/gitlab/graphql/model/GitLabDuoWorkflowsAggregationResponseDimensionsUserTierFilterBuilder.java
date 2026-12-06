package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder {

    private List<Integer> thresholds;

    private GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder() {}

    public static GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder builder() {
        return new GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder();
    }

    public static GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder builder(final GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilter from) {
        return new GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder()
                .thresholds(from.thresholds());
    }

    public GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder thresholds(final List<Integer> thresholds) {
        this.thresholds = thresholds;
        return this;
    }

    public GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilter build() {
        return new GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilter(thresholds);
    }
}
