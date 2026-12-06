package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestParticipantGroupsFilterBuilder {

    private GitLabGroupPermission permissionScope;
    private String search;
    private Boolean soloOwned;
    private GitLabGroupSort sort;

    private GitLabMergeRequestParticipantGroupsFilterBuilder() {}

    public static GitLabMergeRequestParticipantGroupsFilterBuilder builder() {
        return new GitLabMergeRequestParticipantGroupsFilterBuilder();
    }

    public static GitLabMergeRequestParticipantGroupsFilterBuilder builder(final GitLabMergeRequestParticipantGroupsFilter from) {
        return new GitLabMergeRequestParticipantGroupsFilterBuilder()
                .permissionScope(from.permissionScope())
                .search(from.search())
                .soloOwned(from.soloOwned())
                .sort(from.sort());
    }

    public GitLabMergeRequestParticipantGroupsFilterBuilder permissionScope(final GitLabGroupPermission permissionScope) {
        this.permissionScope = permissionScope;
        return this;
    }

    public GitLabMergeRequestParticipantGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestParticipantGroupsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabMergeRequestParticipantGroupsFilterBuilder sort(final GitLabGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestParticipantGroupsFilter build() {
        return new GitLabMergeRequestParticipantGroupsFilter(permissionScope, search, soloOwned, sort);
    }
}
