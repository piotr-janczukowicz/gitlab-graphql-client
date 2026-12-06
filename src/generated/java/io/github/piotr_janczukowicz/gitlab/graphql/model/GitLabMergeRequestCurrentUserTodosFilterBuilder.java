package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestCurrentUserTodosFilterBuilder {

    private GitLabTodoStateEnum state;
    private String noteId;

    private GitLabMergeRequestCurrentUserTodosFilterBuilder() {}

    public static GitLabMergeRequestCurrentUserTodosFilterBuilder builder() {
        return new GitLabMergeRequestCurrentUserTodosFilterBuilder();
    }

    public static GitLabMergeRequestCurrentUserTodosFilterBuilder builder(final GitLabMergeRequestCurrentUserTodosFilter from) {
        return new GitLabMergeRequestCurrentUserTodosFilterBuilder()
                .state(from.state())
                .noteId(from.noteId());
    }

    public GitLabMergeRequestCurrentUserTodosFilterBuilder state(final GitLabTodoStateEnum state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestCurrentUserTodosFilterBuilder noteId(final String noteId) {
        this.noteId = noteId;
        return this;
    }

    public GitLabMergeRequestCurrentUserTodosFilter build() {
        return new GitLabMergeRequestCurrentUserTodosFilter(state, noteId);
    }
}
