package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestsAggregationScopeAggregatedFilterBuilder {

    private List<GitLabAggregationOrder> orderBy;

    private GitLabMergeRequestsAggregationScopeAggregatedFilterBuilder() {}

    public static GitLabMergeRequestsAggregationScopeAggregatedFilterBuilder builder() {
        return new GitLabMergeRequestsAggregationScopeAggregatedFilterBuilder();
    }

    public static GitLabMergeRequestsAggregationScopeAggregatedFilterBuilder builder(final GitLabMergeRequestsAggregationScopeAggregatedFilter from) {
        return new GitLabMergeRequestsAggregationScopeAggregatedFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitLabMergeRequestsAggregationScopeAggregatedFilterBuilder orderBy(final List<GitLabAggregationOrder> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabMergeRequestsAggregationScopeAggregatedFilter build() {
        return new GitLabMergeRequestsAggregationScopeAggregatedFilter(orderBy);
    }
}
