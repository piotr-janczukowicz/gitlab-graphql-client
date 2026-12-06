package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCurrentUserTodosSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetCurrentUserTodosSelectorImpl implements GitLabWorkItemWidgetCurrentUserTodosSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetCurrentUserTodosSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> currentUserTodos(
            final Paging paging,
            final GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilter filter,
            final Function<GitLabTodoSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "currentUserTodos",
                child -> selection.apply(new GitLabTodoSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("state", "TodoStateEnum", filter.state(), GitLabTodoStateEnum::value),
                Argument.of("noteId", "NoteID", filter.noteId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> currentUserTodos(
            final Paging paging, final Function<GitLabTodoSelector, R> selection) {
        return currentUserTodos(
                paging,
                GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
