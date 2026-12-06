package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoWorkflowsAggregationScopeAggregatedFilterBuilder {

    private List<GitLabAggregationOrder> orderBy;

    private GitLabDuoWorkflowsAggregationScopeAggregatedFilterBuilder() {}

    public static GitLabDuoWorkflowsAggregationScopeAggregatedFilterBuilder builder() {
        return new GitLabDuoWorkflowsAggregationScopeAggregatedFilterBuilder();
    }

    public static GitLabDuoWorkflowsAggregationScopeAggregatedFilterBuilder builder(final GitLabDuoWorkflowsAggregationScopeAggregatedFilter from) {
        return new GitLabDuoWorkflowsAggregationScopeAggregatedFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitLabDuoWorkflowsAggregationScopeAggregatedFilterBuilder orderBy(final List<GitLabAggregationOrder> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabDuoWorkflowsAggregationScopeAggregatedFilter build() {
        return new GitLabDuoWorkflowsAggregationScopeAggregatedFilter(orderBy);
    }
}
