package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStateCountsTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemStateCountsTypeSelectorImpl implements GitLabWorkItemStateCountsTypeSelector {

    private final Cursor cursor;

    GitLabWorkItemStateCountsTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer all() {
        return cursor.scalar("all", LeafType.INT);
    }

    @Override
    public @Nullable Integer closed() {
        return cursor.scalar("closed", LeafType.INT);
    }

    @Override
    public @Nullable Integer opened() {
        return cursor.scalar("opened", LeafType.INT);
    }
}
