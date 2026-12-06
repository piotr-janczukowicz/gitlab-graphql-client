package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSidebarSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabNamespaceSidebarSelectorImpl implements GitLabNamespaceSidebarSelector {

    private final Cursor cursor;

    GitLabNamespaceSidebarSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer openEpicsCount() {
        return cursor.scalar("openEpicsCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer openIssuesCount() {
        return cursor.scalar("openIssuesCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer openMergeRequestsCount() {
        return cursor.scalar("openMergeRequestsCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer openWorkItemsCount() {
        return cursor.scalar("openWorkItemsCount", LeafType.INT);
    }
}
