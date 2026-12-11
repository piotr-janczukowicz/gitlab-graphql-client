package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralListCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabArtifactCentralListCountSelectorImpl implements GitLabArtifactCentralListCountSelector {

    private final Cursor cursor;

    GitLabArtifactCentralListCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public boolean hasMore() {
        return cursor.requiredScalar("hasMore", LeafType.BOOLEAN);
    }
}
