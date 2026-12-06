package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemCreateFromTaskPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemCreateFromTaskPayloadSelectorImpl implements GitLabWorkItemCreateFromTaskPayloadSelector {

    private final Cursor cursor;

    GitLabWorkItemCreateFromTaskPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R newWorkItem(final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object("newWorkItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItem(final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object("workItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }
}
