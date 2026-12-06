package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMcpMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMcpMetricsSelectorImpl implements GitLabMcpMetricsSelector {

    private final Cursor cursor;

    GitLabMcpMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer finishMcpToolCallEventCount() {
        return cursor.scalar("finishMcpToolCallEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer startMcpToolCallEventCount() {
        return cursor.scalar("startMcpToolCallEventCount", LeafType.INT);
    }
}
