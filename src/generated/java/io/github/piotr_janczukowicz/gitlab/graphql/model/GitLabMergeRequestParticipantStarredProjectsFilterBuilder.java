package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestParticipantStarredProjectsFilterBuilder {

    private String search;
    private Boolean active;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private String programmingLanguageName;

    private GitLabMergeRequestParticipantStarredProjectsFilterBuilder() {}

    public static GitLabMergeRequestParticipantStarredProjectsFilterBuilder builder() {
        return new GitLabMergeRequestParticipantStarredProjectsFilterBuilder();
    }

    public static GitLabMergeRequestParticipantStarredProjectsFilterBuilder builder(final GitLabMergeRequestParticipantStarredProjectsFilter from) {
        return new GitLabMergeRequestParticipantStarredProjectsFilterBuilder()
                .search(from.search())
                .active(from.active())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .programmingLanguageName(from.programmingLanguageName());
    }

    public GitLabMergeRequestParticipantStarredProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestParticipantStarredProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabMergeRequestParticipantStarredProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestParticipantStarredProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabMergeRequestParticipantStarredProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabMergeRequestParticipantStarredProjectsFilter build() {
        return new GitLabMergeRequestParticipantStarredProjectsFilter(search, active, sort, minAccessLevel, programmingLanguageName);
    }
}
