package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicBoardListsFilterBuilder {

    private String id;
    private GitLabEpicFilters epicFilters;

    private GitLabEpicBoardListsFilterBuilder() {}

    public static GitLabEpicBoardListsFilterBuilder builder() {
        return new GitLabEpicBoardListsFilterBuilder();
    }

    public static GitLabEpicBoardListsFilterBuilder builder(final GitLabEpicBoardListsFilter from) {
        return new GitLabEpicBoardListsFilterBuilder()
                .id(from.id())
                .epicFilters(from.epicFilters());
    }

    public GitLabEpicBoardListsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabEpicBoardListsFilterBuilder epicFilters(final GitLabEpicFilters epicFilters) {
        this.epicFilters = epicFilters;
        return this;
    }

    public GitLabEpicBoardListsFilter build() {
        return new GitLabEpicBoardListsFilter(id, epicFilters);
    }
}
