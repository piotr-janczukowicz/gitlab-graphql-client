package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder() {}

    public static GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder builder() {
        return new GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder();
    }

    public static GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder builder(final GitLabContributionsAggregationResponseDimensionsCreatedAtFilter from) {
        return new GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabContributionsAggregationResponseDimensionsCreatedAtFilter build() {
        return new GitLabContributionsAggregationResponseDimensionsCreatedAtFilter(granularity, origin);
    }
}
