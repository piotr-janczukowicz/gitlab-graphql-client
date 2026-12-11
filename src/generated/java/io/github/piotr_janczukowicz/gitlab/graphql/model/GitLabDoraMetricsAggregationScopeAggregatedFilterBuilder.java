package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder {

    private List<GitLabAggregationOrder> orderBy;

    private GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder() {}

    public static GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder builder() {
        return new GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder();
    }

    public static GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder builder(final GitLabDoraMetricsAggregationScopeAggregatedFilter from) {
        return new GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder orderBy(final List<GitLabAggregationOrder> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabDoraMetricsAggregationScopeAggregatedFilter build() {
        return new GitLabDoraMetricsAggregationScopeAggregatedFilter(orderBy);
    }
}
