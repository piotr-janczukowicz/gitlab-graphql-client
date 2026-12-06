package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestParticipantContributedProjectsFilterBuilder {

    private String search;
    private GitLabProjectSort sort;
    private GitLabAccessLevelEnum minAccessLevel;
    private Boolean includePersonal;
    private String programmingLanguageName;
    private Boolean active;

    private GitLabMergeRequestParticipantContributedProjectsFilterBuilder() {}

    public static GitLabMergeRequestParticipantContributedProjectsFilterBuilder builder() {
        return new GitLabMergeRequestParticipantContributedProjectsFilterBuilder();
    }

    public static GitLabMergeRequestParticipantContributedProjectsFilterBuilder builder(final GitLabMergeRequestParticipantContributedProjectsFilter from) {
        return new GitLabMergeRequestParticipantContributedProjectsFilterBuilder()
                .search(from.search())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .includePersonal(from.includePersonal())
                .programmingLanguageName(from.programmingLanguageName())
                .active(from.active());
    }

    public GitLabMergeRequestParticipantContributedProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestParticipantContributedProjectsFilterBuilder sort(final GitLabProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestParticipantContributedProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabMergeRequestParticipantContributedProjectsFilterBuilder includePersonal(final Boolean includePersonal) {
        this.includePersonal = includePersonal;
        return this;
    }

    public GitLabMergeRequestParticipantContributedProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabMergeRequestParticipantContributedProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabMergeRequestParticipantContributedProjectsFilter build() {
        return new GitLabMergeRequestParticipantContributedProjectsFilter(search, sort, minAccessLevel, includePersonal, programmingLanguageName, active);
    }
}
