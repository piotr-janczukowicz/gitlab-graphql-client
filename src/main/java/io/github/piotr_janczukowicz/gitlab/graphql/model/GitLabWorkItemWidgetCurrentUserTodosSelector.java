package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetCurrentUserTodosSelector {

    <R extends @Nullable Object> Connection<R> currentUserTodos(
            Paging paging,
            GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilter filter,
            Function<GitLabTodoSelector, R> selection);

    <R extends @Nullable Object> Connection<R> currentUserTodos(
            Paging paging, Function<GitLabTodoSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
