package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCoreGroupsFilterBuilder {

    private GitLabGroupPermission permissionScope;
    private String search;
    private Boolean soloOwned;
    private GitLabGroupSort sort;

    private GitLabUserCoreGroupsFilterBuilder() {}

    public static GitLabUserCoreGroupsFilterBuilder builder() {
        return new GitLabUserCoreGroupsFilterBuilder();
    }

    public static GitLabUserCoreGroupsFilterBuilder builder(final GitLabUserCoreGroupsFilter from) {
        return new GitLabUserCoreGroupsFilterBuilder()
                .permissionScope(from.permissionScope())
                .search(from.search())
                .soloOwned(from.soloOwned())
                .sort(from.sort());
    }

    public GitLabUserCoreGroupsFilterBuilder permissionScope(final GitLabGroupPermission permissionScope) {
        this.permissionScope = permissionScope;
        return this;
    }

    public GitLabUserCoreGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabUserCoreGroupsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabUserCoreGroupsFilterBuilder sort(final GitLabGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabUserCoreGroupsFilter build() {
        return new GitLabUserCoreGroupsFilter(permissionScope, search, soloOwned, sort);
    }
}
