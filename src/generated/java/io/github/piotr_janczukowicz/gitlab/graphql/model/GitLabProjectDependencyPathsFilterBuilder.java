package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDependencyPathsFilterBuilder {

    private String after;
    private String before;
    private Integer limit;

    private GitLabProjectDependencyPathsFilterBuilder() {}

    public static GitLabProjectDependencyPathsFilterBuilder builder() {
        return new GitLabProjectDependencyPathsFilterBuilder();
    }

    public static GitLabProjectDependencyPathsFilterBuilder builder(final GitLabProjectDependencyPathsFilter from) {
        return new GitLabProjectDependencyPathsFilterBuilder()
                .after(from.after())
                .before(from.before())
                .limit(from.limit());
    }

    public GitLabProjectDependencyPathsFilterBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitLabProjectDependencyPathsFilterBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitLabProjectDependencyPathsFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabProjectDependencyPathsFilter build() {
        return new GitLabProjectDependencyPathsFilter(after, before, limit);
    }
}
