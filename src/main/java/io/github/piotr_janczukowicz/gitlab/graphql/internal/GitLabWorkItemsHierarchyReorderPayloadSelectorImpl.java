package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemsHierarchyReorderPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemsHierarchyReorderPayloadSelectorImpl
        implements GitLabWorkItemsHierarchyReorderPayloadSelector {

    private final Cursor cursor;

    GitLabWorkItemsHierarchyReorderPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R adjacentWorkItem(
            final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object("adjacentWorkItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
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
    public <R extends @Nullable Object> @Nullable R parentWorkItem(
            final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object("parentWorkItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItem(final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object("workItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }
}
