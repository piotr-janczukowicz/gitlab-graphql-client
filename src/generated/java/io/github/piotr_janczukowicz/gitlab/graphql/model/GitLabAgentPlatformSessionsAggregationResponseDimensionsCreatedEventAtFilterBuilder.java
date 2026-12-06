package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder() {}

    public static GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder builder() {
        return new GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder();
    }

    public static GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder builder(final GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilter from) {
        return new GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilter build() {
        return new GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilter(granularity, origin);
    }
}
