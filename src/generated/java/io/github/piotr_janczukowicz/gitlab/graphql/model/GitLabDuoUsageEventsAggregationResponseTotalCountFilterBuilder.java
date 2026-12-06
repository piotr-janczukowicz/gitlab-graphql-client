package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder {

    private List<String> event;

    private GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder() {}

    public static GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder builder() {
        return new GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder();
    }

    public static GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder builder(final GitLabDuoUsageEventsAggregationResponseTotalCountFilter from) {
        return new GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder()
                .event(from.event());
    }

    public GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder event(final List<String> event) {
        this.event = event;
        return this;
    }

    public GitLabDuoUsageEventsAggregationResponseTotalCountFilter build() {
        return new GitLabDuoUsageEventsAggregationResponseTotalCountFilter(event);
    }
}
