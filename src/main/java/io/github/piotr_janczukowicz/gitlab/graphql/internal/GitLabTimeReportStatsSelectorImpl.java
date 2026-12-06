package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeReportStatsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTimeReportStatsSelectorImpl implements GitLabTimeReportStatsSelector {

    private final Cursor cursor;

    GitLabTimeReportStatsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R complete(
            final Function<GitLabTimeboxMetricsSelector, R> selection) {
        return cursor.object("complete", child -> selection.apply(new GitLabTimeboxMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R incomplete(
            final Function<GitLabTimeboxMetricsSelector, R> selection) {
        return cursor.object("incomplete", child -> selection.apply(new GitLabTimeboxMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R total(final Function<GitLabTimeboxMetricsSelector, R> selection) {
        return cursor.object("total", child -> selection.apply(new GitLabTimeboxMetricsSelectorImpl(child)));
    }
}
