package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAutocompletedUserStarredProjectsFilterBuilder {

    private String search;
    private Boolean active;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private String programmingLanguageName;

    private GitLabAutocompletedUserStarredProjectsFilterBuilder() {}

    public static GitLabAutocompletedUserStarredProjectsFilterBuilder builder() {
        return new GitLabAutocompletedUserStarredProjectsFilterBuilder();
    }

    public static GitLabAutocompletedUserStarredProjectsFilterBuilder builder(final GitLabAutocompletedUserStarredProjectsFilter from) {
        return new GitLabAutocompletedUserStarredProjectsFilterBuilder()
                .search(from.search())
                .active(from.active())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .programmingLanguageName(from.programmingLanguageName());
    }

    public GitLabAutocompletedUserStarredProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabAutocompletedUserStarredProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAutocompletedUserStarredProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAutocompletedUserStarredProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabAutocompletedUserStarredProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabAutocompletedUserStarredProjectsFilter build() {
        return new GitLabAutocompletedUserStarredProjectsFilter(search, active, sort, minAccessLevel, programmingLanguageName);
    }
}
