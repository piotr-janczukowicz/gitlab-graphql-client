package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAssigneeGroupsFilterBuilder {

    private GitLabGroupPermission permissionScope;
    private String search;
    private Boolean soloOwned;
    private GitLabGroupSort sort;

    private GitLabMergeRequestAssigneeGroupsFilterBuilder() {}

    public static GitLabMergeRequestAssigneeGroupsFilterBuilder builder() {
        return new GitLabMergeRequestAssigneeGroupsFilterBuilder();
    }

    public static GitLabMergeRequestAssigneeGroupsFilterBuilder builder(final GitLabMergeRequestAssigneeGroupsFilter from) {
        return new GitLabMergeRequestAssigneeGroupsFilterBuilder()
                .permissionScope(from.permissionScope())
                .search(from.search())
                .soloOwned(from.soloOwned())
                .sort(from.sort());
    }

    public GitLabMergeRequestAssigneeGroupsFilterBuilder permissionScope(final GitLabGroupPermission permissionScope) {
        this.permissionScope = permissionScope;
        return this;
    }

    public GitLabMergeRequestAssigneeGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestAssigneeGroupsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabMergeRequestAssigneeGroupsFilterBuilder sort(final GitLabGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestAssigneeGroupsFilter build() {
        return new GitLabMergeRequestAssigneeGroupsFilter(permissionScope, search, soloOwned, sort);
    }
}
