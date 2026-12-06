package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabEpicListMetadataSelectorImpl implements GitLabEpicListMetadataSelector {

    private final Cursor cursor;

    GitLabEpicListMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer epicsCount() {
        return cursor.scalar("epicsCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer totalWeight() {
        return cursor.scalar("totalWeight", LeafType.INT);
    }
}
