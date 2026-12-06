package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAutocompletedUserContributedProjectsFilterBuilder {

    private String search;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private Boolean includePersonal;
    private String programmingLanguageName;
    private Boolean active;

    private GitLabAutocompletedUserContributedProjectsFilterBuilder() {}

    public static GitLabAutocompletedUserContributedProjectsFilterBuilder builder() {
        return new GitLabAutocompletedUserContributedProjectsFilterBuilder();
    }

    public static GitLabAutocompletedUserContributedProjectsFilterBuilder builder(final GitLabAutocompletedUserContributedProjectsFilter from) {
        return new GitLabAutocompletedUserContributedProjectsFilterBuilder()
                .search(from.search())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .includePersonal(from.includePersonal())
                .programmingLanguageName(from.programmingLanguageName())
                .active(from.active());
    }

    public GitLabAutocompletedUserContributedProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabAutocompletedUserContributedProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAutocompletedUserContributedProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabAutocompletedUserContributedProjectsFilterBuilder includePersonal(final Boolean includePersonal) {
        this.includePersonal = includePersonal;
        return this;
    }

    public GitLabAutocompletedUserContributedProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabAutocompletedUserContributedProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAutocompletedUserContributedProjectsFilter build() {
        return new GitLabAutocompletedUserContributedProjectsFilter(search, sort, minAccessLevel, includePersonal, programmingLanguageName, active);
    }
}
