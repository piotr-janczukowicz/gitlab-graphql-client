package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestReviewerContributedProjectsFilterBuilder {

    private String search;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private Boolean includePersonal;
    private String programmingLanguageName;
    private Boolean active;

    private GitLabMergeRequestReviewerContributedProjectsFilterBuilder() {}

    public static GitLabMergeRequestReviewerContributedProjectsFilterBuilder builder() {
        return new GitLabMergeRequestReviewerContributedProjectsFilterBuilder();
    }

    public static GitLabMergeRequestReviewerContributedProjectsFilterBuilder builder(final GitLabMergeRequestReviewerContributedProjectsFilter from) {
        return new GitLabMergeRequestReviewerContributedProjectsFilterBuilder()
                .search(from.search())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .includePersonal(from.includePersonal())
                .programmingLanguageName(from.programmingLanguageName())
                .active(from.active());
    }

    public GitLabMergeRequestReviewerContributedProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestReviewerContributedProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestReviewerContributedProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabMergeRequestReviewerContributedProjectsFilterBuilder includePersonal(final Boolean includePersonal) {
        this.includePersonal = includePersonal;
        return this;
    }

    public GitLabMergeRequestReviewerContributedProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabMergeRequestReviewerContributedProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabMergeRequestReviewerContributedProjectsFilter build() {
        return new GitLabMergeRequestReviewerContributedProjectsFilter(search, sort, minAccessLevel, includePersonal, programmingLanguageName, active);
    }
}
