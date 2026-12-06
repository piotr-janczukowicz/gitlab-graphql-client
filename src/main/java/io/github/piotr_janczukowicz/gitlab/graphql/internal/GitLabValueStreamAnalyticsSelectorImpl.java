package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabValueStreamAnalyticsSelectorImpl implements GitLabValueStreamAnalyticsSelector {

    private final Cursor cursor;

    GitLabValueStreamAnalyticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aggregationStatus(
            final Function<GitLabAggregationStatusSelector, R> selection) {
        return cursor.object(
                "aggregationStatus", child -> selection.apply(new GitLabAggregationStatusSelectorImpl(child)));
    }
}
