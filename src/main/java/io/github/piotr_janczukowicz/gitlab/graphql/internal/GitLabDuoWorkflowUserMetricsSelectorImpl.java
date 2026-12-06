package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowUserMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowUserMetricsSelectorImpl implements GitLabDuoWorkflowUserMetricsSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowUserMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer duoWorkflowWorkloadCompletedEventCount() {
        return cursor.scalar("duoWorkflowWorkloadCompletedEventCount", LeafType.INT);
    }

    @Override
    public @Nullable LocalDate lastDuoActivityOn() {
        return cursor.scalar("lastDuoActivityOn", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable Integer totalEventCount() {
        return cursor.scalar("totalEventCount", LeafType.INT);
    }
}
