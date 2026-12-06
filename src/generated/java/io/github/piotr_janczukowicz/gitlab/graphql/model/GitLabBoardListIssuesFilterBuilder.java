package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBoardListIssuesFilterBuilder {

    private GitLabBoardIssueInput filters;

    private GitLabBoardListIssuesFilterBuilder() {}

    public static GitLabBoardListIssuesFilterBuilder builder() {
        return new GitLabBoardListIssuesFilterBuilder();
    }

    public static GitLabBoardListIssuesFilterBuilder builder(final GitLabBoardListIssuesFilter from) {
        return new GitLabBoardListIssuesFilterBuilder()
                .filters(from.filters());
    }

    public GitLabBoardListIssuesFilterBuilder filters(final GitLabBoardIssueInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabBoardListIssuesFilter build() {
        return new GitLabBoardListIssuesFilter(filters);
    }
}
