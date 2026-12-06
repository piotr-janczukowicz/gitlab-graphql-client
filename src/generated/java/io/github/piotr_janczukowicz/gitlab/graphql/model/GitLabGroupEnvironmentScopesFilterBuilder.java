package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupEnvironmentScopesFilterBuilder {

    private String name;
    private String search;

    private GitLabGroupEnvironmentScopesFilterBuilder() {}

    public static GitLabGroupEnvironmentScopesFilterBuilder builder() {
        return new GitLabGroupEnvironmentScopesFilterBuilder();
    }

    public static GitLabGroupEnvironmentScopesFilterBuilder builder(final GitLabGroupEnvironmentScopesFilter from) {
        return new GitLabGroupEnvironmentScopesFilterBuilder()
                .name(from.name())
                .search(from.search());
    }

    public GitLabGroupEnvironmentScopesFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupEnvironmentScopesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupEnvironmentScopesFilter build() {
        return new GitLabGroupEnvironmentScopesFilter(name, search);
    }
}
