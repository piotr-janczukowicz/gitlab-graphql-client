package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabTimeboxMetricsSelectorImpl implements GitLabTimeboxMetricsSelector {

    private final Cursor cursor;

    GitLabTimeboxMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public int weight() {
        return cursor.requiredScalar("weight", LeafType.INT);
    }
}
