package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCurrentUserGroupsFilterBuilder {

    private GitLabGroupPermission permissionScope;
    private String search;
    private Boolean soloOwned;
    private GitLabGroupSort sort;

    private GitLabCurrentUserGroupsFilterBuilder() {}

    public static GitLabCurrentUserGroupsFilterBuilder builder() {
        return new GitLabCurrentUserGroupsFilterBuilder();
    }

    public static GitLabCurrentUserGroupsFilterBuilder builder(final GitLabCurrentUserGroupsFilter from) {
        return new GitLabCurrentUserGroupsFilterBuilder()
                .permissionScope(from.permissionScope())
                .search(from.search())
                .soloOwned(from.soloOwned())
                .sort(from.sort());
    }

    public GitLabCurrentUserGroupsFilterBuilder permissionScope(final GitLabGroupPermission permissionScope) {
        this.permissionScope = permissionScope;
        return this;
    }

    public GitLabCurrentUserGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCurrentUserGroupsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabCurrentUserGroupsFilterBuilder sort(final GitLabGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabCurrentUserGroupsFilter build() {
        return new GitLabCurrentUserGroupsFilter(permissionScope, search, soloOwned, sort);
    }
}
