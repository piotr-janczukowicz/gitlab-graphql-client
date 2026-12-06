package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeCoverageSummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabCodeCoverageSummarySelectorImpl implements GitLabCodeCoverageSummarySelector {

    private final Cursor cursor;

    GitLabCodeCoverageSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double averageCoverage() {
        return cursor.scalar("averageCoverage", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer coverageCount() {
        return cursor.scalar("coverageCount", LeafType.INT);
    }

    @Override
    public @Nullable LocalDate lastUpdatedOn() {
        return cursor.scalar("lastUpdatedOn", LeafType.LOCAL_DATE);
    }
}
