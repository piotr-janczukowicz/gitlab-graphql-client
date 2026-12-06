package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAssigneeStarredProjectsFilterBuilder {

    private String search;
    private Boolean active;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private String programmingLanguageName;

    private GitLabMergeRequestAssigneeStarredProjectsFilterBuilder() {}

    public static GitLabMergeRequestAssigneeStarredProjectsFilterBuilder builder() {
        return new GitLabMergeRequestAssigneeStarredProjectsFilterBuilder();
    }

    public static GitLabMergeRequestAssigneeStarredProjectsFilterBuilder builder(final GitLabMergeRequestAssigneeStarredProjectsFilter from) {
        return new GitLabMergeRequestAssigneeStarredProjectsFilterBuilder()
                .search(from.search())
                .active(from.active())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .programmingLanguageName(from.programmingLanguageName());
    }

    public GitLabMergeRequestAssigneeStarredProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestAssigneeStarredProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabMergeRequestAssigneeStarredProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestAssigneeStarredProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabMergeRequestAssigneeStarredProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabMergeRequestAssigneeStarredProjectsFilter build() {
        return new GitLabMergeRequestAssigneeStarredProjectsFilter(search, active, sort, minAccessLevel, programmingLanguageName);
    }
}
