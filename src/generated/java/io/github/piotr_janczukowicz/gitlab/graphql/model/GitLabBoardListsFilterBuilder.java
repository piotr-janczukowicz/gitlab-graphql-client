package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBoardListsFilterBuilder {

    private String id;
    private GitLabBoardIssueInput issueFilters;

    private GitLabBoardListsFilterBuilder() {}

    public static GitLabBoardListsFilterBuilder builder() {
        return new GitLabBoardListsFilterBuilder();
    }

    public static GitLabBoardListsFilterBuilder builder(final GitLabBoardListsFilter from) {
        return new GitLabBoardListsFilterBuilder()
                .id(from.id())
                .issueFilters(from.issueFilters());
    }

    public GitLabBoardListsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabBoardListsFilterBuilder issueFilters(final GitLabBoardIssueInput issueFilters) {
        this.issueFilters = issueFilters;
        return this;
    }

    public GitLabBoardListsFilter build() {
        return new GitLabBoardListsFilter(id, issueFilters);
    }
}
