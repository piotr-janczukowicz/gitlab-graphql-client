package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder() {}

    public static GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder builder() {
        return new GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder();
    }

    public static GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder builder(final GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilter from) {
        return new GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilter build() {
        return new GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilter(granularity, origin);
    }
}
