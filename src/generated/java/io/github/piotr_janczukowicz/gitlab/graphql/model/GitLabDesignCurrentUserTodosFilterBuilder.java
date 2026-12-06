package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDesignCurrentUserTodosFilterBuilder {

    private GitLabTodoStateEnum state;
    private String noteId;

    private GitLabDesignCurrentUserTodosFilterBuilder() {}

    public static GitLabDesignCurrentUserTodosFilterBuilder builder() {
        return new GitLabDesignCurrentUserTodosFilterBuilder();
    }

    public static GitLabDesignCurrentUserTodosFilterBuilder builder(final GitLabDesignCurrentUserTodosFilter from) {
        return new GitLabDesignCurrentUserTodosFilterBuilder()
                .state(from.state())
                .noteId(from.noteId());
    }

    public GitLabDesignCurrentUserTodosFilterBuilder state(final GitLabTodoStateEnum state) {
        this.state = state;
        return this;
    }

    public GitLabDesignCurrentUserTodosFilterBuilder noteId(final String noteId) {
        this.noteId = noteId;
        return this;
    }

    public GitLabDesignCurrentUserTodosFilter build() {
        return new GitLabDesignCurrentUserTodosFilter(state, noteId);
    }
}
