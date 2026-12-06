package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder() {}

    public static GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder builder() {
        return new GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder();
    }

    public static GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder builder(final GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilter from) {
        return new GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilter build() {
        return new GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilter(granularity, origin);
    }
}
