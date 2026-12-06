package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder() {}

    public static GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder builder() {
        return new GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder();
    }

    public static GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder builder(final GitLabPipelinesAggregationResponseDimensionsStartedAtFilter from) {
        return new GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabPipelinesAggregationResponseDimensionsStartedAtFilter build() {
        return new GitLabPipelinesAggregationResponseDimensionsStartedAtFilter(granularity, origin);
    }
}
