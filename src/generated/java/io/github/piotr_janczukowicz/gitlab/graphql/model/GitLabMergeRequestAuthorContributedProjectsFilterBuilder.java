package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAuthorContributedProjectsFilterBuilder {

    private String search;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private Boolean includePersonal;
    private String programmingLanguageName;
    private Boolean active;

    private GitLabMergeRequestAuthorContributedProjectsFilterBuilder() {}

    public static GitLabMergeRequestAuthorContributedProjectsFilterBuilder builder() {
        return new GitLabMergeRequestAuthorContributedProjectsFilterBuilder();
    }

    public static GitLabMergeRequestAuthorContributedProjectsFilterBuilder builder(final GitLabMergeRequestAuthorContributedProjectsFilter from) {
        return new GitLabMergeRequestAuthorContributedProjectsFilterBuilder()
                .search(from.search())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .includePersonal(from.includePersonal())
                .programmingLanguageName(from.programmingLanguageName())
                .active(from.active());
    }

    public GitLabMergeRequestAuthorContributedProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestAuthorContributedProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestAuthorContributedProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabMergeRequestAuthorContributedProjectsFilterBuilder includePersonal(final Boolean includePersonal) {
        this.includePersonal = includePersonal;
        return this;
    }

    public GitLabMergeRequestAuthorContributedProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabMergeRequestAuthorContributedProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabMergeRequestAuthorContributedProjectsFilter build() {
        return new GitLabMergeRequestAuthorContributedProjectsFilter(search, sort, minAccessLevel, includePersonal, programmingLanguageName, active);
    }
}
