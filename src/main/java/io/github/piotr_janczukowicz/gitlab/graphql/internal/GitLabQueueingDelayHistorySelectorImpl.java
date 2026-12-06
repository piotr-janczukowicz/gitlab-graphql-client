package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueueingDelayHistorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueueingHistoryTimeSeriesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabQueueingDelayHistorySelectorImpl implements GitLabQueueingDelayHistorySelector {

    private final Cursor cursor;

    GitLabQueueingDelayHistorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> timeSeries(
            final Function<GitLabQueueingHistoryTimeSeriesSelector, R> selection) {
        return cursor.list(
                "timeSeries", child -> selection.apply(new GitLabQueueingHistoryTimeSeriesSelectorImpl(child)));
    }
}
