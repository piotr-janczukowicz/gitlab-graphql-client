package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder() {}

    public static GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder builder() {
        return new GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder();
    }

    public static GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder builder(final GitLabDoraMetricsAggregationResponseDimensionsDateFilter from) {
        return new GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabDoraMetricsAggregationResponseDimensionsDateFilter build() {
        return new GitLabDoraMetricsAggregationResponseDimensionsDateFilter(granularity, origin);
    }
}
