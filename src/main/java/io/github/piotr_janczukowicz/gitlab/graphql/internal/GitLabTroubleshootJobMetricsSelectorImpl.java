package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTroubleshootJobMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabTroubleshootJobMetricsSelectorImpl implements GitLabTroubleshootJobMetricsSelector {

    private final Cursor cursor;

    GitLabTroubleshootJobMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer troubleshootJobEventCount() {
        return cursor.scalar("troubleshootJobEventCount", LeafType.INT);
    }
}
