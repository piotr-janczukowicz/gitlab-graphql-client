package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCurrentUserStarredProjectsFilterBuilder {

    private String search;
    private Boolean active;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private String programmingLanguageName;

    private GitLabCurrentUserStarredProjectsFilterBuilder() {}

    public static GitLabCurrentUserStarredProjectsFilterBuilder builder() {
        return new GitLabCurrentUserStarredProjectsFilterBuilder();
    }

    public static GitLabCurrentUserStarredProjectsFilterBuilder builder(final GitLabCurrentUserStarredProjectsFilter from) {
        return new GitLabCurrentUserStarredProjectsFilterBuilder()
                .search(from.search())
                .active(from.active())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .programmingLanguageName(from.programmingLanguageName());
    }

    public GitLabCurrentUserStarredProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCurrentUserStarredProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabCurrentUserStarredProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabCurrentUserStarredProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabCurrentUserStarredProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabCurrentUserStarredProjectsFilter build() {
        return new GitLabCurrentUserStarredProjectsFilter(search, active, sort, minAccessLevel, programmingLanguageName);
    }
}
