package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAddOnUserStarredProjectsFilterBuilder {

    private String search;
    private Boolean active;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private String programmingLanguageName;

    private GitLabAddOnUserStarredProjectsFilterBuilder() {}

    public static GitLabAddOnUserStarredProjectsFilterBuilder builder() {
        return new GitLabAddOnUserStarredProjectsFilterBuilder();
    }

    public static GitLabAddOnUserStarredProjectsFilterBuilder builder(final GitLabAddOnUserStarredProjectsFilter from) {
        return new GitLabAddOnUserStarredProjectsFilterBuilder()
                .search(from.search())
                .active(from.active())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .programmingLanguageName(from.programmingLanguageName());
    }

    public GitLabAddOnUserStarredProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabAddOnUserStarredProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAddOnUserStarredProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAddOnUserStarredProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabAddOnUserStarredProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabAddOnUserStarredProjectsFilter build() {
        return new GitLabAddOnUserStarredProjectsFilter(search, active, sort, minAccessLevel, programmingLanguageName);
    }
}
