package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBoardEpicCurrentUserTodosFilterBuilder {

    private GitLabTodoStateEnum state;
    private String noteId;

    private GitLabBoardEpicCurrentUserTodosFilterBuilder() {}

    public static GitLabBoardEpicCurrentUserTodosFilterBuilder builder() {
        return new GitLabBoardEpicCurrentUserTodosFilterBuilder();
    }

    public static GitLabBoardEpicCurrentUserTodosFilterBuilder builder(final GitLabBoardEpicCurrentUserTodosFilter from) {
        return new GitLabBoardEpicCurrentUserTodosFilterBuilder()
                .state(from.state())
                .noteId(from.noteId());
    }

    public GitLabBoardEpicCurrentUserTodosFilterBuilder state(final GitLabTodoStateEnum state) {
        this.state = state;
        return this;
    }

    public GitLabBoardEpicCurrentUserTodosFilterBuilder noteId(final String noteId) {
        this.noteId = noteId;
        return this;
    }

    public GitLabBoardEpicCurrentUserTodosFilter build() {
        return new GitLabBoardEpicCurrentUserTodosFilter(state, noteId);
    }
}
