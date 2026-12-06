package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathPageInfoSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyPathPageInfoSelectorImpl implements GitLabDependencyPathPageInfoSelector {

    private final Cursor cursor;

    GitLabDependencyPathPageInfoSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String endCursor() {
        return cursor.scalar("endCursor", LeafType.STRING);
    }

    @Override
    public boolean hasNextPage() {
        return cursor.requiredScalar("hasNextPage", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasPreviousPage() {
        return cursor.requiredScalar("hasPreviousPage", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String startCursor() {
        return cursor.scalar("startCursor", LeafType.STRING);
    }
}
