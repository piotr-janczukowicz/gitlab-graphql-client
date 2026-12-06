package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabForkDetailsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabForkDetailsSelectorImpl implements GitLabForkDetailsSelector {

    private final Cursor cursor;

    GitLabForkDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer ahead() {
        return cursor.scalar("ahead", LeafType.INT);
    }

    @Override
    public @Nullable Integer behind() {
        return cursor.scalar("behind", LeafType.INT);
    }

    @Override
    public @Nullable Boolean hasConflicts() {
        return cursor.scalar("hasConflicts", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean isSyncing() {
        return cursor.scalar("isSyncing", LeafType.BOOLEAN);
    }
}
