package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffStatsSummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabDiffStatsSummarySelectorImpl implements GitLabDiffStatsSummarySelector {

    private final Cursor cursor;

    GitLabDiffStatsSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int additions() {
        return cursor.requiredScalar("additions", LeafType.INT);
    }

    @Override
    public int changes() {
        return cursor.requiredScalar("changes", LeafType.INT);
    }

    @Override
    public int deletions() {
        return cursor.requiredScalar("deletions", LeafType.INT);
    }

    @Override
    public int fileCount() {
        return cursor.requiredScalar("fileCount", LeafType.INT);
    }
}
