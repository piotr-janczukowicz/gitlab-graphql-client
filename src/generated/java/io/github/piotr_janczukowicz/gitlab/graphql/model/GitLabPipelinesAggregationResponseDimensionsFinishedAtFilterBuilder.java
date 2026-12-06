package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder() {}

    public static GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder builder() {
        return new GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder();
    }

    public static GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder builder(final GitLabPipelinesAggregationResponseDimensionsFinishedAtFilter from) {
        return new GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabPipelinesAggregationResponseDimensionsFinishedAtFilter build() {
        return new GitLabPipelinesAggregationResponseDimensionsFinishedAtFilter(granularity, origin);
    }
}
