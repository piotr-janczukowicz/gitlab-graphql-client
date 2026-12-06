package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPathLocksFilterBuilder {

    private String path;

    private GitLabProjectPathLocksFilterBuilder() {}

    public static GitLabProjectPathLocksFilterBuilder builder() {
        return new GitLabProjectPathLocksFilterBuilder();
    }

    public static GitLabProjectPathLocksFilterBuilder builder(final GitLabProjectPathLocksFilter from) {
        return new GitLabProjectPathLocksFilterBuilder()
                .path(from.path());
    }

    public GitLabProjectPathLocksFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectPathLocksFilter build() {
        return new GitLabProjectPathLocksFilter(path);
    }
}
