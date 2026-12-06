package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectBoardsFilterBuilder {

    private String id;

    private GitLabProjectBoardsFilterBuilder() {}

    public static GitLabProjectBoardsFilterBuilder builder() {
        return new GitLabProjectBoardsFilterBuilder();
    }

    public static GitLabProjectBoardsFilterBuilder builder(final GitLabProjectBoardsFilter from) {
        return new GitLabProjectBoardsFilterBuilder()
                .id(from.id());
    }

    public GitLabProjectBoardsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectBoardsFilter build() {
        return new GitLabProjectBoardsFilter(id);
    }
}
