package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetCurrentUserTodosInputBuilder {

    private GitLabWorkItemTodoUpdateAction action;
    private String todoId;

    private GitLabWorkItemWidgetCurrentUserTodosInputBuilder() {}

    public static GitLabWorkItemWidgetCurrentUserTodosInputBuilder builder() {
        return new GitLabWorkItemWidgetCurrentUserTodosInputBuilder();
    }

    public static GitLabWorkItemWidgetCurrentUserTodosInputBuilder builder(final GitLabWorkItemWidgetCurrentUserTodosInput from) {
        return new GitLabWorkItemWidgetCurrentUserTodosInputBuilder()
                .action(from.action())
                .todoId(from.todoId());
    }

    public GitLabWorkItemWidgetCurrentUserTodosInputBuilder action(final GitLabWorkItemTodoUpdateAction action) {
        this.action = action;
        return this;
    }

    public GitLabWorkItemWidgetCurrentUserTodosInputBuilder todoId(final String todoId) {
        this.todoId = todoId;
        return this;
    }

    public GitLabWorkItemWidgetCurrentUserTodosInput build() {
        return new GitLabWorkItemWidgetCurrentUserTodosInput(action, todoId);
    }
}
