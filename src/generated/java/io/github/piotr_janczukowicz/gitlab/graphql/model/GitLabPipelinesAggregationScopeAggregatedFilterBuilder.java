package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPipelinesAggregationScopeAggregatedFilterBuilder {

    private List<GitLabAggregationOrder> orderBy;

    private GitLabPipelinesAggregationScopeAggregatedFilterBuilder() {}

    public static GitLabPipelinesAggregationScopeAggregatedFilterBuilder builder() {
        return new GitLabPipelinesAggregationScopeAggregatedFilterBuilder();
    }

    public static GitLabPipelinesAggregationScopeAggregatedFilterBuilder builder(final GitLabPipelinesAggregationScopeAggregatedFilter from) {
        return new GitLabPipelinesAggregationScopeAggregatedFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitLabPipelinesAggregationScopeAggregatedFilterBuilder orderBy(final List<GitLabAggregationOrder> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabPipelinesAggregationScopeAggregatedFilter build() {
        return new GitLabPipelinesAggregationScopeAggregatedFilter(orderBy);
    }
}
