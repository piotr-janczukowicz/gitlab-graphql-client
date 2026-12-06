package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryEpicBoardListFilterBuilder {

    private GitLabEpicFilters epicFilters;

    private GitLabQueryEpicBoardListFilterBuilder() {}

    public static GitLabQueryEpicBoardListFilterBuilder builder() {
        return new GitLabQueryEpicBoardListFilterBuilder();
    }

    public static GitLabQueryEpicBoardListFilterBuilder builder(final GitLabQueryEpicBoardListFilter from) {
        return new GitLabQueryEpicBoardListFilterBuilder()
                .epicFilters(from.epicFilters());
    }

    public GitLabQueryEpicBoardListFilterBuilder epicFilters(final GitLabEpicFilters epicFilters) {
        this.epicFilters = epicFilters;
        return this;
    }

    public GitLabQueryEpicBoardListFilter build() {
        return new GitLabQueryEpicBoardListFilter(epicFilters);
    }
}
