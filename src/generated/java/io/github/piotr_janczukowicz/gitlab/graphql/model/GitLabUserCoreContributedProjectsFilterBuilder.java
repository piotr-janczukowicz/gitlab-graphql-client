package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCoreContributedProjectsFilterBuilder {

    private String search;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private Boolean includePersonal;
    private String programmingLanguageName;
    private Boolean active;

    private GitLabUserCoreContributedProjectsFilterBuilder() {}

    public static GitLabUserCoreContributedProjectsFilterBuilder builder() {
        return new GitLabUserCoreContributedProjectsFilterBuilder();
    }

    public static GitLabUserCoreContributedProjectsFilterBuilder builder(final GitLabUserCoreContributedProjectsFilter from) {
        return new GitLabUserCoreContributedProjectsFilterBuilder()
                .search(from.search())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .includePersonal(from.includePersonal())
                .programmingLanguageName(from.programmingLanguageName())
                .active(from.active());
    }

    public GitLabUserCoreContributedProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabUserCoreContributedProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabUserCoreContributedProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabUserCoreContributedProjectsFilterBuilder includePersonal(final Boolean includePersonal) {
        this.includePersonal = includePersonal;
        return this;
    }

    public GitLabUserCoreContributedProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabUserCoreContributedProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabUserCoreContributedProjectsFilter build() {
        return new GitLabUserCoreContributedProjectsFilter(search, sort, minAccessLevel, includePersonal, programmingLanguageName, active);
    }
}
