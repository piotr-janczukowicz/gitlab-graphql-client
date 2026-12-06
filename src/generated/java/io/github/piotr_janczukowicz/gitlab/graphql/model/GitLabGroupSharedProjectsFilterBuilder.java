package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSharedProjectsFilterBuilder {

    private String search;
    private String sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private String programmingLanguageName;
    private Boolean active;

    private GitLabGroupSharedProjectsFilterBuilder() {}

    public static GitLabGroupSharedProjectsFilterBuilder builder() {
        return new GitLabGroupSharedProjectsFilterBuilder();
    }

    public static GitLabGroupSharedProjectsFilterBuilder builder(final GitLabGroupSharedProjectsFilter from) {
        return new GitLabGroupSharedProjectsFilterBuilder()
                .search(from.search())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .programmingLanguageName(from.programmingLanguageName())
                .active(from.active());
    }

    public GitLabGroupSharedProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupSharedProjectsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupSharedProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabGroupSharedProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabGroupSharedProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupSharedProjectsFilter build() {
        return new GitLabGroupSharedProjectsFilter(search, sort, minAccessLevel, programmingLanguageName, active);
    }
}
