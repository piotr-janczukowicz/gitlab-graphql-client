package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabContributionsAggregationScopeAggregatedFilterBuilder {

    private List<GitLabAggregationOrder> orderBy;

    private GitLabContributionsAggregationScopeAggregatedFilterBuilder() {}

    public static GitLabContributionsAggregationScopeAggregatedFilterBuilder builder() {
        return new GitLabContributionsAggregationScopeAggregatedFilterBuilder();
    }

    public static GitLabContributionsAggregationScopeAggregatedFilterBuilder builder(final GitLabContributionsAggregationScopeAggregatedFilter from) {
        return new GitLabContributionsAggregationScopeAggregatedFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitLabContributionsAggregationScopeAggregatedFilterBuilder orderBy(final List<GitLabAggregationOrder> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabContributionsAggregationScopeAggregatedFilter build() {
        return new GitLabContributionsAggregationScopeAggregatedFilter(orderBy);
    }
}
