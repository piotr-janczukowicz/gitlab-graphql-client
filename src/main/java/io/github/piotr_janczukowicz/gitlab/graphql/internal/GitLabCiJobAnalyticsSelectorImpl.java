package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobAnalyticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobAnalyticsStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiJobAnalyticsSelectorImpl implements GitLabCiJobAnalyticsSelector {

    private final Cursor cursor;

    GitLabCiJobAnalyticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String stageName() {
        return cursor.scalar("stageName", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R statistics(
            final Function<GitLabCiJobAnalyticsStatisticsSelector, R> selection) {
        return cursor.object(
                "statistics", child -> selection.apply(new GitLabCiJobAnalyticsStatisticsSelectorImpl(child)));
    }
}
