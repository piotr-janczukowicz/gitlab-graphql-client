package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoToolCallsAggregationScopeAggregatedFilterBuilder {

    private List<GitLabAggregationOrder> orderBy;

    private GitLabDuoToolCallsAggregationScopeAggregatedFilterBuilder() {}

    public static GitLabDuoToolCallsAggregationScopeAggregatedFilterBuilder builder() {
        return new GitLabDuoToolCallsAggregationScopeAggregatedFilterBuilder();
    }

    public static GitLabDuoToolCallsAggregationScopeAggregatedFilterBuilder builder(final GitLabDuoToolCallsAggregationScopeAggregatedFilter from) {
        return new GitLabDuoToolCallsAggregationScopeAggregatedFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitLabDuoToolCallsAggregationScopeAggregatedFilterBuilder orderBy(final List<GitLabAggregationOrder> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabDuoToolCallsAggregationScopeAggregatedFilter build() {
        return new GitLabDuoToolCallsAggregationScopeAggregatedFilter(orderBy);
    }
}
