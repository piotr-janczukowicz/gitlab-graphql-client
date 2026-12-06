package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestReviewerStarredProjectsFilterBuilder {

    private String search;
    private Boolean active;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private String programmingLanguageName;

    private GitLabMergeRequestReviewerStarredProjectsFilterBuilder() {}

    public static GitLabMergeRequestReviewerStarredProjectsFilterBuilder builder() {
        return new GitLabMergeRequestReviewerStarredProjectsFilterBuilder();
    }

    public static GitLabMergeRequestReviewerStarredProjectsFilterBuilder builder(final GitLabMergeRequestReviewerStarredProjectsFilter from) {
        return new GitLabMergeRequestReviewerStarredProjectsFilterBuilder()
                .search(from.search())
                .active(from.active())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .programmingLanguageName(from.programmingLanguageName());
    }

    public GitLabMergeRequestReviewerStarredProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestReviewerStarredProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabMergeRequestReviewerStarredProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestReviewerStarredProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabMergeRequestReviewerStarredProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabMergeRequestReviewerStarredProjectsFilter build() {
        return new GitLabMergeRequestReviewerStarredProjectsFilter(search, active, sort, minAccessLevel, programmingLanguageName);
    }
}
