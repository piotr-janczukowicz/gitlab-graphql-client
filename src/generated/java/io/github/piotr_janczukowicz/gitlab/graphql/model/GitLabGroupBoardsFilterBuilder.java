package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupBoardsFilterBuilder {

    private String id;

    private GitLabGroupBoardsFilterBuilder() {}

    public static GitLabGroupBoardsFilterBuilder builder() {
        return new GitLabGroupBoardsFilterBuilder();
    }

    public static GitLabGroupBoardsFilterBuilder builder(final GitLabGroupBoardsFilter from) {
        return new GitLabGroupBoardsFilterBuilder()
                .id(from.id());
    }

    public GitLabGroupBoardsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupBoardsFilter build() {
        return new GitLabGroupBoardsFilter(id);
    }
}
