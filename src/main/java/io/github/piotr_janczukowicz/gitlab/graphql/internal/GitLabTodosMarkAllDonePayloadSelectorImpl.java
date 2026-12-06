package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodosMarkAllDonePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTodosMarkAllDonePayloadSelectorImpl implements GitLabTodosMarkAllDonePayloadSelector {

    private final Cursor cursor;

    GitLabTodosMarkAllDonePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> todos(final Function<GitLabTodoSelector, R> selection) {
        return cursor.requiredList("todos", child -> selection.apply(new GitLabTodoSelectorImpl(child)));
    }
}
