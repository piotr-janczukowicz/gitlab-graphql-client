package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder {

    private Integer depth;

    private GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder() {}

    public static GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder builder() {
        return new GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder();
    }

    public static GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder builder(final GitLabDuoToolCallsAggregationResponseDimensionsGroupFilter from) {
        return new GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder()
                .depth(from.depth());
    }

    public GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder depth(final Integer depth) {
        this.depth = depth;
        return this;
    }

    public GitLabDuoToolCallsAggregationResponseDimensionsGroupFilter build() {
        return new GitLabDuoToolCallsAggregationResponseDimensionsGroupFilter(depth);
    }
}
