package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder() {}

    public static GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder builder() {
        return new GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder();
    }

    public static GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder builder(final GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilter from) {
        return new GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilter build() {
        return new GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilter(granularity, origin);
    }
}
