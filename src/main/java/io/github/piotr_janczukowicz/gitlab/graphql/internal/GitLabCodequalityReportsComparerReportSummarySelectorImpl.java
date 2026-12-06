package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportSummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCodequalityReportsComparerReportSummarySelectorImpl
        implements GitLabCodequalityReportsComparerReportSummarySelector {

    private final Cursor cursor;

    GitLabCodequalityReportsComparerReportSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer errored() {
        return cursor.scalar("errored", LeafType.INT);
    }

    @Override
    public @Nullable Integer resolved() {
        return cursor.scalar("resolved", LeafType.INT);
    }

    @Override
    public @Nullable Integer total() {
        return cursor.scalar("total", LeafType.INT);
    }
}
