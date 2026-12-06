package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder {

    private Integer depth;

    private GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder() {}

    public static GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder builder() {
        return new GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder();
    }

    public static GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder builder(final GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilter from) {
        return new GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder()
                .depth(from.depth());
    }

    public GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder depth(final Integer depth) {
        this.depth = depth;
        return this;
    }

    public GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilter build() {
        return new GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilter(depth);
    }
}
