package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAddOnUserGroupsFilterBuilder {

    private GitLabGroupPermission permissionScope;
    private String search;
    private Boolean soloOwned;
    private GitLabGroupSort sort;

    private GitLabAddOnUserGroupsFilterBuilder() {}

    public static GitLabAddOnUserGroupsFilterBuilder builder() {
        return new GitLabAddOnUserGroupsFilterBuilder();
    }

    public static GitLabAddOnUserGroupsFilterBuilder builder(final GitLabAddOnUserGroupsFilter from) {
        return new GitLabAddOnUserGroupsFilterBuilder()
                .permissionScope(from.permissionScope())
                .search(from.search())
                .soloOwned(from.soloOwned())
                .sort(from.sort());
    }

    public GitLabAddOnUserGroupsFilterBuilder permissionScope(final GitLabGroupPermission permissionScope) {
        this.permissionScope = permissionScope;
        return this;
    }

    public GitLabAddOnUserGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabAddOnUserGroupsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabAddOnUserGroupsFilterBuilder sort(final GitLabGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAddOnUserGroupsFilter build() {
        return new GitLabAddOnUserGroupsFilter(permissionScope, search, soloOwned, sort);
    }
}
