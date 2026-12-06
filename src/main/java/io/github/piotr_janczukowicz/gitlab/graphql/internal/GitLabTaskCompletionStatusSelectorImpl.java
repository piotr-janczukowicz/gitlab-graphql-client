package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTaskCompletionStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabTaskCompletionStatusSelectorImpl implements GitLabTaskCompletionStatusSelector {

    private final Cursor cursor;

    GitLabTaskCompletionStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int completedCount() {
        return cursor.requiredScalar("completedCount", LeafType.INT);
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }
}
