package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeCoverageActivitySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabCodeCoverageActivitySelectorImpl implements GitLabCodeCoverageActivitySelector {

    private final Cursor cursor;

    GitLabCodeCoverageActivitySelectorImpl(final Cursor cursor) {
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
    public LocalDate date() {
        return cursor.requiredScalar("date", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable Integer projectCount() {
        return cursor.scalar("projectCount", LeafType.INT);
    }
}
