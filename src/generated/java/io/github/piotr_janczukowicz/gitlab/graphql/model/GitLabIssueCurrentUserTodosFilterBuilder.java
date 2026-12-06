package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueCurrentUserTodosFilterBuilder {

    private GitLabTodoStateEnum state;
    private String noteId;

    private GitLabIssueCurrentUserTodosFilterBuilder() {}

    public static GitLabIssueCurrentUserTodosFilterBuilder builder() {
        return new GitLabIssueCurrentUserTodosFilterBuilder();
    }

    public static GitLabIssueCurrentUserTodosFilterBuilder builder(final GitLabIssueCurrentUserTodosFilter from) {
        return new GitLabIssueCurrentUserTodosFilterBuilder()
                .state(from.state())
                .noteId(from.noteId());
    }

    public GitLabIssueCurrentUserTodosFilterBuilder state(final GitLabTodoStateEnum state) {
        this.state = state;
        return this;
    }

    public GitLabIssueCurrentUserTodosFilterBuilder noteId(final String noteId) {
        this.noteId = noteId;
        return this;
    }

    public GitLabIssueCurrentUserTodosFilter build() {
        return new GitLabIssueCurrentUserTodosFilter(state, noteId);
    }
}
