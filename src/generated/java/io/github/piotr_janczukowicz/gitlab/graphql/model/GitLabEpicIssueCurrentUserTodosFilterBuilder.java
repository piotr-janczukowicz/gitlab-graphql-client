package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicIssueCurrentUserTodosFilterBuilder {

    private GitLabTodoStateEnum state;
    private String noteId;

    private GitLabEpicIssueCurrentUserTodosFilterBuilder() {}

    public static GitLabEpicIssueCurrentUserTodosFilterBuilder builder() {
        return new GitLabEpicIssueCurrentUserTodosFilterBuilder();
    }

    public static GitLabEpicIssueCurrentUserTodosFilterBuilder builder(final GitLabEpicIssueCurrentUserTodosFilter from) {
        return new GitLabEpicIssueCurrentUserTodosFilterBuilder()
                .state(from.state())
                .noteId(from.noteId());
    }

    public GitLabEpicIssueCurrentUserTodosFilterBuilder state(final GitLabTodoStateEnum state) {
        this.state = state;
        return this;
    }

    public GitLabEpicIssueCurrentUserTodosFilterBuilder noteId(final String noteId) {
        this.noteId = noteId;
        return this;
    }

    public GitLabEpicIssueCurrentUserTodosFilter build() {
        return new GitLabEpicIssueCurrentUserTodosFilter(state, noteId);
    }
}
