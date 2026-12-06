package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSharedGroupsFilterBuilder {

    private String search;
    private GitLabGroupSort sort;

    private GitLabGroupSharedGroupsFilterBuilder() {}

    public static GitLabGroupSharedGroupsFilterBuilder builder() {
        return new GitLabGroupSharedGroupsFilterBuilder();
    }

    public static GitLabGroupSharedGroupsFilterBuilder builder(final GitLabGroupSharedGroupsFilter from) {
        return new GitLabGroupSharedGroupsFilterBuilder()
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabGroupSharedGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupSharedGroupsFilterBuilder sort(final GitLabGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupSharedGroupsFilter build() {
        return new GitLabGroupSharedGroupsFilter(search, sort);
    }
}
