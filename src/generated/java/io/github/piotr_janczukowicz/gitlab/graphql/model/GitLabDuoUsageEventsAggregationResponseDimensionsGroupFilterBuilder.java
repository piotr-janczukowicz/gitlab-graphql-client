package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder {

    private Integer depth;

    private GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder() {}

    public static GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder builder() {
        return new GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder();
    }

    public static GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder builder(final GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilter from) {
        return new GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder()
                .depth(from.depth());
    }

    public GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder depth(final Integer depth) {
        this.depth = depth;
        return this;
    }

    public GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilter build() {
        return new GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilter(depth);
    }
}
