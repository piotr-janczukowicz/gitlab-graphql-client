package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder {

    private GitLabTodoStateEnum state;
    private String noteId;

    private GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder() {}

    public static GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder builder() {
        return new GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder();
    }

    public static GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder builder(final GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilter from) {
        return new GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder()
                .state(from.state())
                .noteId(from.noteId());
    }

    public GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder state(final GitLabTodoStateEnum state) {
        this.state = state;
        return this;
    }

    public GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder noteId(final String noteId) {
        this.noteId = noteId;
        return this;
    }

    public GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilter build() {
        return new GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilter(state, noteId);
    }
}
