package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilterBuilder {

    private List<GitLabAggregationOrder> orderBy;

    private GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilterBuilder() {}

    public static GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilterBuilder builder() {
        return new GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilterBuilder();
    }

    public static GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilterBuilder builder(final GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilter from) {
        return new GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilterBuilder orderBy(final List<GitLabAggregationOrder> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilter build() {
        return new GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilter(orderBy);
    }
}
