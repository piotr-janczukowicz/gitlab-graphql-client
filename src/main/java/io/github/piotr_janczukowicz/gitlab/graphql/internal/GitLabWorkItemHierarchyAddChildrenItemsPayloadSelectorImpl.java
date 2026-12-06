package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemHierarchyAddChildrenItemsPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemHierarchyAddChildrenItemsPayloadSelectorImpl
        implements GitLabWorkItemHierarchyAddChildrenItemsPayloadSelector {

    private final Cursor cursor;

    GitLabWorkItemHierarchyAddChildrenItemsPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> addedChildren(final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.requiredList("addedChildren", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
