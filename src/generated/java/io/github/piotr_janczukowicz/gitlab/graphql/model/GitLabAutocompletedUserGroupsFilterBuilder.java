package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAutocompletedUserGroupsFilterBuilder {

    private GitLabGroupPermission permissionScope;
    private String search;
    private Boolean soloOwned;
    private GitLabGroupSort sort;

    private GitLabAutocompletedUserGroupsFilterBuilder() {}

    public static GitLabAutocompletedUserGroupsFilterBuilder builder() {
        return new GitLabAutocompletedUserGroupsFilterBuilder();
    }

    public static GitLabAutocompletedUserGroupsFilterBuilder builder(final GitLabAutocompletedUserGroupsFilter from) {
        return new GitLabAutocompletedUserGroupsFilterBuilder()
                .permissionScope(from.permissionScope())
                .search(from.search())
                .soloOwned(from.soloOwned())
                .sort(from.sort());
    }

    public GitLabAutocompletedUserGroupsFilterBuilder permissionScope(final GitLabGroupPermission permissionScope) {
        this.permissionScope = permissionScope;
        return this;
    }

    public GitLabAutocompletedUserGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabAutocompletedUserGroupsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabAutocompletedUserGroupsFilterBuilder sort(final GitLabGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAutocompletedUserGroupsFilter build() {
        return new GitLabAutocompletedUserGroupsFilter(permissionScope, search, soloOwned, sort);
    }
}
