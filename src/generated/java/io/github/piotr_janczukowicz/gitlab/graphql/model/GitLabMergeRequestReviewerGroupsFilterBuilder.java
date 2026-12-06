package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestReviewerGroupsFilterBuilder {

    private GitLabGroupPermission permissionScope;
    private String search;
    private Boolean soloOwned;
    private GitLabGroupSort sort;

    private GitLabMergeRequestReviewerGroupsFilterBuilder() {}

    public static GitLabMergeRequestReviewerGroupsFilterBuilder builder() {
        return new GitLabMergeRequestReviewerGroupsFilterBuilder();
    }

    public static GitLabMergeRequestReviewerGroupsFilterBuilder builder(final GitLabMergeRequestReviewerGroupsFilter from) {
        return new GitLabMergeRequestReviewerGroupsFilterBuilder()
                .permissionScope(from.permissionScope())
                .search(from.search())
                .soloOwned(from.soloOwned())
                .sort(from.sort());
    }

    public GitLabMergeRequestReviewerGroupsFilterBuilder permissionScope(final GitLabGroupPermission permissionScope) {
        this.permissionScope = permissionScope;
        return this;
    }

    public GitLabMergeRequestReviewerGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestReviewerGroupsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabMergeRequestReviewerGroupsFilterBuilder sort(final GitLabGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestReviewerGroupsFilter build() {
        return new GitLabMergeRequestReviewerGroupsFilter(permissionScope, search, soloOwned, sort);
    }
}
