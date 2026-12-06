package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraPerformanceScoreCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDoraPerformanceScoreCountSelectorImpl implements GitLabDoraPerformanceScoreCountSelector {

    private final Cursor cursor;

    GitLabDoraPerformanceScoreCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer highProjectsCount() {
        return cursor.scalar("highProjectsCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer lowProjectsCount() {
        return cursor.scalar("lowProjectsCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer mediumProjectsCount() {
        return cursor.scalar("mediumProjectsCount", LeafType.INT);
    }

    @Override
    public String metricName() {
        return cursor.requiredScalar("metricName", LeafType.STRING);
    }

    @Override
    public @Nullable Integer noDataProjectsCount() {
        return cursor.scalar("noDataProjectsCount", LeafType.INT);
    }
}
