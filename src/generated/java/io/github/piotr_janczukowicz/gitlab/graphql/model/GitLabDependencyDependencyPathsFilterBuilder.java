package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDependencyDependencyPathsFilterBuilder {

    private String after;
    private String before;
    private Integer limit;

    private GitLabDependencyDependencyPathsFilterBuilder() {}

    public static GitLabDependencyDependencyPathsFilterBuilder builder() {
        return new GitLabDependencyDependencyPathsFilterBuilder();
    }

    public static GitLabDependencyDependencyPathsFilterBuilder builder(final GitLabDependencyDependencyPathsFilter from) {
        return new GitLabDependencyDependencyPathsFilterBuilder()
                .after(from.after())
                .before(from.before())
                .limit(from.limit());
    }

    public GitLabDependencyDependencyPathsFilterBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitLabDependencyDependencyPathsFilterBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitLabDependencyDependencyPathsFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabDependencyDependencyPathsFilter build() {
        return new GitLabDependencyDependencyPathsFilter(after, before, limit);
    }
}
