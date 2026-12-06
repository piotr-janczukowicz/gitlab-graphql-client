package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesCountByDaySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;

final class GitLabVulnerabilitiesCountByDaySelectorImpl implements GitLabVulnerabilitiesCountByDaySelector {

    private final Cursor cursor;

    GitLabVulnerabilitiesCountByDaySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int critical() {
        return cursor.requiredScalar("critical", LeafType.INT);
    }

    @Override
    public LocalDate date() {
        return cursor.requiredScalar("date", LeafType.LOCAL_DATE);
    }

    @Override
    public int high() {
        return cursor.requiredScalar("high", LeafType.INT);
    }

    @Override
    public int info() {
        return cursor.requiredScalar("info", LeafType.INT);
    }

    @Override
    public int low() {
        return cursor.requiredScalar("low", LeafType.INT);
    }

    @Override
    public int medium() {
        return cursor.requiredScalar("medium", LeafType.INT);
    }

    @Override
    public int total() {
        return cursor.requiredScalar("total", LeafType.INT);
    }

    @Override
    public int unknown() {
        return cursor.requiredScalar("unknown", LeafType.INT);
    }
}
