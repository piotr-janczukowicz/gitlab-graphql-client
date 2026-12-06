package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder() {}

    public static GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder builder() {
        return new GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder();
    }

    public static GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder builder(final GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilter from) {
        return new GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilter build() {
        return new GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilter(granularity, origin);
    }
}
