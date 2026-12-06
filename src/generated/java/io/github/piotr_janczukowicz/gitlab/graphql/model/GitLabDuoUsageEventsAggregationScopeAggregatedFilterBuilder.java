package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder {

    private List<GitLabAggregationOrder> orderBy;
    private Integer featuresCountFrom;
    private Integer featuresCountTo;

    private GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder() {}

    public static GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder builder() {
        return new GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder();
    }

    public static GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder builder(final GitLabDuoUsageEventsAggregationScopeAggregatedFilter from) {
        return new GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder()
                .orderBy(from.orderBy())
                .featuresCountFrom(from.featuresCountFrom())
                .featuresCountTo(from.featuresCountTo());
    }

    public GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder orderBy(final List<GitLabAggregationOrder> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder featuresCountFrom(final Integer featuresCountFrom) {
        this.featuresCountFrom = featuresCountFrom;
        return this;
    }

    public GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder featuresCountTo(final Integer featuresCountTo) {
        this.featuresCountTo = featuresCountTo;
        return this;
    }

    public GitLabDuoUsageEventsAggregationScopeAggregatedFilter build() {
        return new GitLabDuoUsageEventsAggregationScopeAggregatedFilter(orderBy, featuresCountFrom, featuresCountTo);
    }
}
