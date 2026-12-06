package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportTotalSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabTestReportTotalSelectorImpl implements GitLabTestReportTotalSelector {

    private final Cursor cursor;

    GitLabTestReportTotalSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer count() {
        return cursor.scalar("count", LeafType.INT);
    }

    @Override
    public @Nullable Integer error() {
        return cursor.scalar("error", LeafType.INT);
    }

    @Override
    public @Nullable Integer failed() {
        return cursor.scalar("failed", LeafType.INT);
    }

    @Override
    public @Nullable Integer skipped() {
        return cursor.scalar("skipped", LeafType.INT);
    }

    @Override
    public @Nullable Integer success() {
        return cursor.scalar("success", LeafType.INT);
    }

    @Override
    public @Nullable String suiteError() {
        return cursor.scalar("suiteError", LeafType.STRING);
    }

    @Override
    public @Nullable Double time() {
        return cursor.scalar("time", LeafType.FLOAT);
    }
}
