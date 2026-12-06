package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffStatsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabDiffStatsSelectorImpl implements GitLabDiffStatsSelector {

    private final Cursor cursor;

    GitLabDiffStatsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int additions() {
        return cursor.requiredScalar("additions", LeafType.INT);
    }

    @Override
    public int deletions() {
        return cursor.requiredScalar("deletions", LeafType.INT);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }
}
