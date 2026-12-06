package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCoreStarredProjectsFilterBuilder {

    private String search;
    private Boolean active;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private String programmingLanguageName;

    private GitLabUserCoreStarredProjectsFilterBuilder() {}

    public static GitLabUserCoreStarredProjectsFilterBuilder builder() {
        return new GitLabUserCoreStarredProjectsFilterBuilder();
    }

    public static GitLabUserCoreStarredProjectsFilterBuilder builder(final GitLabUserCoreStarredProjectsFilter from) {
        return new GitLabUserCoreStarredProjectsFilterBuilder()
                .search(from.search())
                .active(from.active())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .programmingLanguageName(from.programmingLanguageName());
    }

    public GitLabUserCoreStarredProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabUserCoreStarredProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabUserCoreStarredProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabUserCoreStarredProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabUserCoreStarredProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabUserCoreStarredProjectsFilter build() {
        return new GitLabUserCoreStarredProjectsFilter(search, active, sort, minAccessLevel, programmingLanguageName);
    }
}
