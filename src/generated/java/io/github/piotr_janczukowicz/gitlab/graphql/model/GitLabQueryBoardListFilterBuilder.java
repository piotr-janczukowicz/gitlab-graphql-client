package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryBoardListFilterBuilder {

    private GitLabBoardIssueInput issueFilters;

    private GitLabQueryBoardListFilterBuilder() {}

    public static GitLabQueryBoardListFilterBuilder builder() {
        return new GitLabQueryBoardListFilterBuilder();
    }

    public static GitLabQueryBoardListFilterBuilder builder(final GitLabQueryBoardListFilter from) {
        return new GitLabQueryBoardListFilterBuilder()
                .issueFilters(from.issueFilters());
    }

    public GitLabQueryBoardListFilterBuilder issueFilters(final GitLabBoardIssueInput issueFilters) {
        this.issueFilters = issueFilters;
        return this;
    }

    public GitLabQueryBoardListFilter build() {
        return new GitLabQueryBoardListFilter(issueFilters);
    }
}
