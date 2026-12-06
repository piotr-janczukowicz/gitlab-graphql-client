package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMttrOverTimeBucketSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMttrOverTimeByReportTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMttrOverTimeBySeveritySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMttrOverTimeBucketSelectorImpl implements GitLabMttrOverTimeBucketSelector {

    private final Cursor cursor;

    GitLabMttrOverTimeBucketSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> byReportType(
            final Function<GitLabMttrOverTimeByReportTypeSelector, R> selection) {
        return cursor.requiredList(
                "byReportType", child -> selection.apply(new GitLabMttrOverTimeByReportTypeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> bySeverity(
            final Function<GitLabMttrOverTimeBySeveritySelector, R> selection) {
        return cursor.requiredList(
                "bySeverity", child -> selection.apply(new GitLabMttrOverTimeBySeveritySelectorImpl(child)));
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public LocalDate endDate() {
        return cursor.requiredScalar("endDate", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable Double mttr() {
        return cursor.scalar("mttr", LeafType.FLOAT);
    }

    @Override
    public LocalDate startDate() {
        return cursor.requiredScalar("startDate", LeafType.LOCAL_DATE);
    }

    @Override
    public double sumDays() {
        return cursor.requiredScalar("sumDays", LeafType.FLOAT);
    }
}
