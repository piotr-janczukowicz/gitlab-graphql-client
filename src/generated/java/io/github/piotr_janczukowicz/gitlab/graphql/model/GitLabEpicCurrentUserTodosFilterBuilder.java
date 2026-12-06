package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicCurrentUserTodosFilterBuilder {

    private GitLabTodoStateEnum state;
    private String noteId;

    private GitLabEpicCurrentUserTodosFilterBuilder() {}

    public static GitLabEpicCurrentUserTodosFilterBuilder builder() {
        return new GitLabEpicCurrentUserTodosFilterBuilder();
    }

    public static GitLabEpicCurrentUserTodosFilterBuilder builder(final GitLabEpicCurrentUserTodosFilter from) {
        return new GitLabEpicCurrentUserTodosFilterBuilder()
                .state(from.state())
                .noteId(from.noteId());
    }

    public GitLabEpicCurrentUserTodosFilterBuilder state(final GitLabTodoStateEnum state) {
        this.state = state;
        return this;
    }

    public GitLabEpicCurrentUserTodosFilterBuilder noteId(final String noteId) {
        this.noteId = noteId;
        return this;
    }

    public GitLabEpicCurrentUserTodosFilter build() {
        return new GitLabEpicCurrentUserTodosFilter(state, noteId);
    }
}
