package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder {

    private Integer depth;

    private GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder() {}

    public static GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder builder() {
        return new GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder();
    }

    public static GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder builder(final GitLabMergeRequestsAggregationResponseDimensionsGroupFilter from) {
        return new GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder()
                .depth(from.depth());
    }

    public GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder depth(final Integer depth) {
        this.depth = depth;
        return this;
    }

    public GitLabMergeRequestsAggregationResponseDimensionsGroupFilter build() {
        return new GitLabMergeRequestsAggregationResponseDimensionsGroupFilter(depth);
    }
}
