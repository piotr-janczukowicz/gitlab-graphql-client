package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder() {}

    public static GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder builder() {
        return new GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder();
    }

    public static GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder builder(final GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilter from) {
        return new GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilter build() {
        return new GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilter(granularity, origin);
    }
}
