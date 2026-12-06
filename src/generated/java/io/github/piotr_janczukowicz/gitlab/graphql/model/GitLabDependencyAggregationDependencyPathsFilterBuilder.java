package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDependencyAggregationDependencyPathsFilterBuilder {

    private String after;
    private String before;
    private Integer limit;

    private GitLabDependencyAggregationDependencyPathsFilterBuilder() {}

    public static GitLabDependencyAggregationDependencyPathsFilterBuilder builder() {
        return new GitLabDependencyAggregationDependencyPathsFilterBuilder();
    }

    public static GitLabDependencyAggregationDependencyPathsFilterBuilder builder(final GitLabDependencyAggregationDependencyPathsFilter from) {
        return new GitLabDependencyAggregationDependencyPathsFilterBuilder()
                .after(from.after())
                .before(from.before())
                .limit(from.limit());
    }

    public GitLabDependencyAggregationDependencyPathsFilterBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitLabDependencyAggregationDependencyPathsFilterBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitLabDependencyAggregationDependencyPathsFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabDependencyAggregationDependencyPathsFilter build() {
        return new GitLabDependencyAggregationDependencyPathsFilter(after, before, limit);
    }
}
