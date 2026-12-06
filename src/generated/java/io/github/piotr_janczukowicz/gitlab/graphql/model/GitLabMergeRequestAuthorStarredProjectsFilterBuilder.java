package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAuthorStarredProjectsFilterBuilder {

    private String search;
    private Boolean active;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private String programmingLanguageName;

    private GitLabMergeRequestAuthorStarredProjectsFilterBuilder() {}

    public static GitLabMergeRequestAuthorStarredProjectsFilterBuilder builder() {
        return new GitLabMergeRequestAuthorStarredProjectsFilterBuilder();
    }

    public static GitLabMergeRequestAuthorStarredProjectsFilterBuilder builder(final GitLabMergeRequestAuthorStarredProjectsFilter from) {
        return new GitLabMergeRequestAuthorStarredProjectsFilterBuilder()
                .search(from.search())
                .active(from.active())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .programmingLanguageName(from.programmingLanguageName());
    }

    public GitLabMergeRequestAuthorStarredProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestAuthorStarredProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabMergeRequestAuthorStarredProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestAuthorStarredProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabMergeRequestAuthorStarredProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabMergeRequestAuthorStarredProjectsFilter build() {
        return new GitLabMergeRequestAuthorStarredProjectsFilter(search, active, sort, minAccessLevel, programmingLanguageName);
    }
}
