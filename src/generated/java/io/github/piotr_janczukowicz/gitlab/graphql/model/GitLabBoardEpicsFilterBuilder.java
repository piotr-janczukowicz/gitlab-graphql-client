package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBoardEpicsFilterBuilder {

    private GitLabBoardIssueInput issueFilters;
    private GitLabEpicSort sort;

    private GitLabBoardEpicsFilterBuilder() {}

    public static GitLabBoardEpicsFilterBuilder builder() {
        return new GitLabBoardEpicsFilterBuilder();
    }

    public static GitLabBoardEpicsFilterBuilder builder(final GitLabBoardEpicsFilter from) {
        return new GitLabBoardEpicsFilterBuilder()
                .issueFilters(from.issueFilters())
                .sort(from.sort());
    }

    public GitLabBoardEpicsFilterBuilder issueFilters(final GitLabBoardIssueInput issueFilters) {
        this.issueFilters = issueFilters;
        return this;
    }

    public GitLabBoardEpicsFilterBuilder sort(final GitLabEpicSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabBoardEpicsFilter build() {
        return new GitLabBoardEpicsFilter(issueFilters, sort);
    }
}
