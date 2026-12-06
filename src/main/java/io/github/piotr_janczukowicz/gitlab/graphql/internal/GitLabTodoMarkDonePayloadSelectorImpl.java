package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoMarkDonePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTodoMarkDonePayloadSelectorImpl implements GitLabTodoMarkDonePayloadSelector {

    private final Cursor cursor;

    GitLabTodoMarkDonePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> R todo(final Function<GitLabTodoSelector, R> selection) {
        return cursor.requiredObject("todo", child -> selection.apply(new GitLabTodoSelectorImpl(child)));
    }
}
