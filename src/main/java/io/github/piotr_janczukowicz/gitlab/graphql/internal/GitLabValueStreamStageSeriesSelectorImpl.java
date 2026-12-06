package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsDateMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageSeriesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabValueStreamStageSeriesSelectorImpl implements GitLabValueStreamStageSeriesSelector {

    private final Cursor cursor;

    GitLabValueStreamStageSeriesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> averageDurations(
            final Function<GitLabValueStreamAnalyticsDateMetricSelector, R> selection) {
        return cursor.list(
                "averageDurations",
                child -> selection.apply(new GitLabValueStreamAnalyticsDateMetricSelectorImpl(child)));
    }
}
