package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupContainerRepositoriesFilterBuilder {

    private String name;
    private GitLabContainerRepositorySort sort;

    private GitLabGroupContainerRepositoriesFilterBuilder() {}

    public static GitLabGroupContainerRepositoriesFilterBuilder builder() {
        return new GitLabGroupContainerRepositoriesFilterBuilder();
    }

    public static GitLabGroupContainerRepositoriesFilterBuilder builder(final GitLabGroupContainerRepositoriesFilter from) {
        return new GitLabGroupContainerRepositoriesFilterBuilder()
                .name(from.name())
                .sort(from.sort());
    }

    public GitLabGroupContainerRepositoriesFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupContainerRepositoriesFilterBuilder sort(final GitLabContainerRepositorySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupContainerRepositoriesFilter build() {
        return new GitLabGroupContainerRepositoriesFilter(name, sort);
    }
}
