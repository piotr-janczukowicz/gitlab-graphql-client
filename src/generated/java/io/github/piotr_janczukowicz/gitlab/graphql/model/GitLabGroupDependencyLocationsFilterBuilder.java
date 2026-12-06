package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupDependencyLocationsFilterBuilder {

    private String search;

    private GitLabGroupDependencyLocationsFilterBuilder() {}

    public static GitLabGroupDependencyLocationsFilterBuilder builder() {
        return new GitLabGroupDependencyLocationsFilterBuilder();
    }

    public static GitLabGroupDependencyLocationsFilterBuilder builder(final GitLabGroupDependencyLocationsFilter from) {
        return new GitLabGroupDependencyLocationsFilterBuilder()
                .search(from.search());
    }

    public GitLabGroupDependencyLocationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupDependencyLocationsFilter build() {
        return new GitLabGroupDependencyLocationsFilter(search);
    }
}
