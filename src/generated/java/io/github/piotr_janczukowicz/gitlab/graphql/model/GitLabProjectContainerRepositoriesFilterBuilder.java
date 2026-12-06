package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectContainerRepositoriesFilterBuilder {

    private String name;
    private GitLabContainerRepositorySort sort;

    private GitLabProjectContainerRepositoriesFilterBuilder() {}

    public static GitLabProjectContainerRepositoriesFilterBuilder builder() {
        return new GitLabProjectContainerRepositoriesFilterBuilder();
    }

    public static GitLabProjectContainerRepositoriesFilterBuilder builder(final GitLabProjectContainerRepositoriesFilter from) {
        return new GitLabProjectContainerRepositoriesFilterBuilder()
                .name(from.name())
                .sort(from.sort());
    }

    public GitLabProjectContainerRepositoriesFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectContainerRepositoriesFilterBuilder sort(final GitLabContainerRepositorySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectContainerRepositoriesFilter build() {
        return new GitLabProjectContainerRepositoriesFilter(name, sort);
    }
}
