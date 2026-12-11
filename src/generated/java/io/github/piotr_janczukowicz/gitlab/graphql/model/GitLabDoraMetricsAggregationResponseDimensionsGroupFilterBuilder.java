package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder {

    private Integer depth;

    private GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder() {}

    public static GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder builder() {
        return new GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder();
    }

    public static GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder builder(final GitLabDoraMetricsAggregationResponseDimensionsGroupFilter from) {
        return new GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder()
                .depth(from.depth());
    }

    public GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder depth(final Integer depth) {
        this.depth = depth;
        return this;
    }

    public GitLabDoraMetricsAggregationResponseDimensionsGroupFilter build() {
        return new GitLabDoraMetricsAggregationResponseDimensionsGroupFilter(depth);
    }
}
