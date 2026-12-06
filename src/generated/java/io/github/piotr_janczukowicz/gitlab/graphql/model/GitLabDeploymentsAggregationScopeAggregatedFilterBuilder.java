package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDeploymentsAggregationScopeAggregatedFilterBuilder {

    private List<GitLabAggregationOrder> orderBy;

    private GitLabDeploymentsAggregationScopeAggregatedFilterBuilder() {}

    public static GitLabDeploymentsAggregationScopeAggregatedFilterBuilder builder() {
        return new GitLabDeploymentsAggregationScopeAggregatedFilterBuilder();
    }

    public static GitLabDeploymentsAggregationScopeAggregatedFilterBuilder builder(final GitLabDeploymentsAggregationScopeAggregatedFilter from) {
        return new GitLabDeploymentsAggregationScopeAggregatedFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitLabDeploymentsAggregationScopeAggregatedFilterBuilder orderBy(final List<GitLabAggregationOrder> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabDeploymentsAggregationScopeAggregatedFilter build() {
        return new GitLabDeploymentsAggregationScopeAggregatedFilter(orderBy);
    }
}
