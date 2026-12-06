package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAgentPlatformSessionsAggregationScopeAggregatedFilterBuilder {

    private List<GitLabAggregationOrder> orderBy;
    private Integer featuresCountFrom;
    private Integer featuresCountTo;

    private GitLabAgentPlatformSessionsAggregationScopeAggregatedFilterBuilder() {}

    public static GitLabAgentPlatformSessionsAggregationScopeAggregatedFilterBuilder builder() {
        return new GitLabAgentPlatformSessionsAggregationScopeAggregatedFilterBuilder();
    }

    public static GitLabAgentPlatformSessionsAggregationScopeAggregatedFilterBuilder builder(final GitLabAgentPlatformSessionsAggregationScopeAggregatedFilter from) {
        return new GitLabAgentPlatformSessionsAggregationScopeAggregatedFilterBuilder()
                .orderBy(from.orderBy())
                .featuresCountFrom(from.featuresCountFrom())
                .featuresCountTo(from.featuresCountTo());
    }

    public GitLabAgentPlatformSessionsAggregationScopeAggregatedFilterBuilder orderBy(final List<GitLabAggregationOrder> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabAgentPlatformSessionsAggregationScopeAggregatedFilterBuilder featuresCountFrom(final Integer featuresCountFrom) {
        this.featuresCountFrom = featuresCountFrom;
        return this;
    }

    public GitLabAgentPlatformSessionsAggregationScopeAggregatedFilterBuilder featuresCountTo(final Integer featuresCountTo) {
        this.featuresCountTo = featuresCountTo;
        return this;
    }

    public GitLabAgentPlatformSessionsAggregationScopeAggregatedFilter build() {
        return new GitLabAgentPlatformSessionsAggregationScopeAggregatedFilter(orderBy, featuresCountFrom, featuresCountTo);
    }
}
