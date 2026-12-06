package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeQualityReportSummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCodeQualityReportSummarySelectorImpl implements GitLabCodeQualityReportSummarySelector {

    private final Cursor cursor;

    GitLabCodeQualityReportSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer blocker() {
        return cursor.scalar("blocker", LeafType.INT);
    }

    @Override
    public @Nullable Integer count() {
        return cursor.scalar("count", LeafType.INT);
    }

    @Override
    public @Nullable Integer critical() {
        return cursor.scalar("critical", LeafType.INT);
    }

    @Override
    public @Nullable Integer info() {
        return cursor.scalar("info", LeafType.INT);
    }

    @Override
    public @Nullable Integer major() {
        return cursor.scalar("major", LeafType.INT);
    }

    @Override
    public @Nullable Integer minor() {
        return cursor.scalar("minor", LeafType.INT);
    }

    @Override
    public @Nullable Integer unknown() {
        return cursor.scalar("unknown", LeafType.INT);
    }
}
