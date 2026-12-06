package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoChatMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDuoChatMetricsSelectorImpl implements GitLabDuoChatMetricsSelector {

    private final Cursor cursor;

    GitLabDuoChatMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer completeDuoChatResponseEventCount() {
        return cursor.scalar("completeDuoChatResponseEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer reportDuoChatTokenUsageEventCount() {
        return cursor.scalar("reportDuoChatTokenUsageEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer requestDuoChatResponseEventCount() {
        return cursor.scalar("requestDuoChatResponseEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer toolFailedDuoChatEventCount() {
        return cursor.scalar("toolFailedDuoChatEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer toolSucceededDuoChatEventCount() {
        return cursor.scalar("toolSucceededDuoChatEventCount", LeafType.INT);
    }
}
