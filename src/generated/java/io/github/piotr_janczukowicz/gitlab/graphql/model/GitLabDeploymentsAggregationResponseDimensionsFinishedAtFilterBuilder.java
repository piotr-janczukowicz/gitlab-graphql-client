package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder() {}

    public static GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder builder() {
        return new GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder();
    }

    public static GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder builder(final GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilter from) {
        return new GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilter build() {
        return new GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilter(granularity, origin);
    }
}
