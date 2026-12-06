package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingProjectsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitIndexingProjectsSelectorImpl implements GitLabOrbitIndexingProjectsSelector {

    private final Cursor cursor;

    GitLabOrbitIndexingProjectsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer gaps() {
        return cursor.scalar("gaps", LeafType.INT);
    }

    @Override
    public @Nullable Integer indexed() {
        return cursor.scalar("indexed", LeafType.INT);
    }

    @Override
    public @Nullable Integer notIndexed() {
        return cursor.scalar("notIndexed", LeafType.INT);
    }

    @Override
    public @Nullable Integer total() {
        return cursor.scalar("total", LeafType.INT);
    }

    @Override
    public @Nullable Integer totalKnown() {
        return cursor.scalar("totalKnown", LeafType.INT);
    }
}
