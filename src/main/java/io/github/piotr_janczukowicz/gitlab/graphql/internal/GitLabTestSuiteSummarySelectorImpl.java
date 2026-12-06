package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestSuiteSummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabTestSuiteSummarySelectorImpl implements GitLabTestSuiteSummarySelector {

    private final Cursor cursor;

    GitLabTestSuiteSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> buildIds() {
        return cursor.scalarList("buildIds", LeafType.STRING);
    }

    @Override
    public @Nullable Integer errorCount() {
        return cursor.scalar("errorCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer failedCount() {
        return cursor.scalar("failedCount", LeafType.INT);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Integer skippedCount() {
        return cursor.scalar("skippedCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer successCount() {
        return cursor.scalar("successCount", LeafType.INT);
    }

    @Override
    public @Nullable String suiteError() {
        return cursor.scalar("suiteError", LeafType.STRING);
    }

    @Override
    public @Nullable Integer totalCount() {
        return cursor.scalar("totalCount", LeafType.INT);
    }

    @Override
    public @Nullable Double totalTime() {
        return cursor.scalar("totalTime", LeafType.FLOAT);
    }
}
