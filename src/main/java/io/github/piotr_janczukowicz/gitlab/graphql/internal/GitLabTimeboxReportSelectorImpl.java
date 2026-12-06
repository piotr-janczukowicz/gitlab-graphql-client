package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBurnupChartDailyTotalsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeReportStatsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxReportErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxReportSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTimeboxReportSelectorImpl implements GitLabTimeboxReportSelector {

    private final Cursor cursor;

    GitLabTimeboxReportSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> burnupTimeSeries(
            final Function<GitLabBurnupChartDailyTotalsSelector, R> selection) {
        return cursor.list(
                "burnupTimeSeries", child -> selection.apply(new GitLabBurnupChartDailyTotalsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R error(
            final Function<GitLabTimeboxReportErrorSelector, R> selection) {
        return cursor.object("error", child -> selection.apply(new GitLabTimeboxReportErrorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R stats(final Function<GitLabTimeReportStatsSelector, R> selection) {
        return cursor.object("stats", child -> selection.apply(new GitLabTimeReportStatsSelectorImpl(child)));
    }
}
