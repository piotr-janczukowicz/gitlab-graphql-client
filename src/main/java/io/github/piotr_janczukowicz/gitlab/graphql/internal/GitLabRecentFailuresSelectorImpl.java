package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRecentFailuresSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabRecentFailuresSelectorImpl implements GitLabRecentFailuresSelector {

    private final Cursor cursor;

    GitLabRecentFailuresSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String baseBranch() {
        return cursor.scalar("baseBranch", LeafType.STRING);
    }

    @Override
    public @Nullable Integer count() {
        return cursor.scalar("count", LeafType.INT);
    }
}
