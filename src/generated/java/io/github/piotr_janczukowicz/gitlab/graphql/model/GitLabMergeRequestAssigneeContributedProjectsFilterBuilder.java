package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAssigneeContributedProjectsFilterBuilder {

    private String search;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private Boolean includePersonal;
    private String programmingLanguageName;
    private Boolean active;

    private GitLabMergeRequestAssigneeContributedProjectsFilterBuilder() {}

    public static GitLabMergeRequestAssigneeContributedProjectsFilterBuilder builder() {
        return new GitLabMergeRequestAssigneeContributedProjectsFilterBuilder();
    }

    public static GitLabMergeRequestAssigneeContributedProjectsFilterBuilder builder(final GitLabMergeRequestAssigneeContributedProjectsFilter from) {
        return new GitLabMergeRequestAssigneeContributedProjectsFilterBuilder()
                .search(from.search())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .includePersonal(from.includePersonal())
                .programmingLanguageName(from.programmingLanguageName())
                .active(from.active());
    }

    public GitLabMergeRequestAssigneeContributedProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestAssigneeContributedProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestAssigneeContributedProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabMergeRequestAssigneeContributedProjectsFilterBuilder includePersonal(final Boolean includePersonal) {
        this.includePersonal = includePersonal;
        return this;
    }

    public GitLabMergeRequestAssigneeContributedProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabMergeRequestAssigneeContributedProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabMergeRequestAssigneeContributedProjectsFilter build() {
        return new GitLabMergeRequestAssigneeContributedProjectsFilter(search, sort, minAccessLevel, includePersonal, programmingLanguageName, active);
    }
}
