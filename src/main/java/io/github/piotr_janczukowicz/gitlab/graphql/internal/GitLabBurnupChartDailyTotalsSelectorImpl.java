package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBurnupChartDailyTotalsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;

final class GitLabBurnupChartDailyTotalsSelectorImpl implements GitLabBurnupChartDailyTotalsSelector {

    private final Cursor cursor;

    GitLabBurnupChartDailyTotalsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int completedCount() {
        return cursor.requiredScalar("completedCount", LeafType.INT);
    }

    @Override
    public int completedWeight() {
        return cursor.requiredScalar("completedWeight", LeafType.INT);
    }

    @Override
    public LocalDate date() {
        return cursor.requiredScalar("date", LeafType.LOCAL_DATE);
    }

    @Override
    public int scopeCount() {
        return cursor.requiredScalar("scopeCount", LeafType.INT);
    }

    @Override
    public int scopeWeight() {
        return cursor.requiredScalar("scopeWeight", LeafType.INT);
    }
}
