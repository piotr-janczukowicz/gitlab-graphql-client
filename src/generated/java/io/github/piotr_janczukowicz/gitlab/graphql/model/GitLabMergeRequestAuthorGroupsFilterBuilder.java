package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAuthorGroupsFilterBuilder {

    private GitLabGroupPermission permissionScope;
    private String search;
    private Boolean soloOwned;
    private GitLabGroupSort sort;

    private GitLabMergeRequestAuthorGroupsFilterBuilder() {}

    public static GitLabMergeRequestAuthorGroupsFilterBuilder builder() {
        return new GitLabMergeRequestAuthorGroupsFilterBuilder();
    }

    public static GitLabMergeRequestAuthorGroupsFilterBuilder builder(final GitLabMergeRequestAuthorGroupsFilter from) {
        return new GitLabMergeRequestAuthorGroupsFilterBuilder()
                .permissionScope(from.permissionScope())
                .search(from.search())
                .soloOwned(from.soloOwned())
                .sort(from.sort());
    }

    public GitLabMergeRequestAuthorGroupsFilterBuilder permissionScope(final GitLabGroupPermission permissionScope) {
        this.permissionScope = permissionScope;
        return this;
    }

    public GitLabMergeRequestAuthorGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestAuthorGroupsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabMergeRequestAuthorGroupsFilterBuilder sort(final GitLabGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestAuthorGroupsFilter build() {
        return new GitLabMergeRequestAuthorGroupsFilter(permissionScope, search, soloOwned, sort);
    }
}
