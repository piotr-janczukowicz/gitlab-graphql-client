package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPostureCountersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityPostureCountersSelectorImpl implements GitLabSecurityPostureCountersSelector {

    private final Cursor cursor;

    GitLabSecurityPostureCountersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int total() {
        return cursor.requiredScalar("total", LeafType.INT);
    }

    @Override
    public int withFailures() {
        return cursor.requiredScalar("withFailures", LeafType.INT);
    }

    @Override
    public int withScanners() {
        return cursor.requiredScalar("withScanners", LeafType.INT);
    }

    @Override
    public int withStale() {
        return cursor.requiredScalar("withStale", LeafType.INT);
    }

    @Override
    public @Nullable Integer withTriageCoverage() {
        return cursor.scalar("withTriageCoverage", LeafType.INT);
    }
}
