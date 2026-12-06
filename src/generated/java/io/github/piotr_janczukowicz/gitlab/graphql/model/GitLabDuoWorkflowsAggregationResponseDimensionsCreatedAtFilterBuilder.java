package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder() {}

    public static GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder builder() {
        return new GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder();
    }

    public static GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder builder(final GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilter from) {
        return new GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilter build() {
        return new GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilter(granularity, origin);
    }
}
