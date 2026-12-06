package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabChatUserMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabChatUserMetricsSelectorImpl implements GitLabChatUserMetricsSelector {

    private final Cursor cursor;

    GitLabChatUserMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer completeDuoChatResponseEventCount() {
        return cursor.scalar("completeDuoChatResponseEventCount", LeafType.INT);
    }

    @Override
    public @Nullable LocalDate lastDuoActivityOn() {
        return cursor.scalar("lastDuoActivityOn", LeafType.LOCAL_DATE);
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

    @Override
    public @Nullable Integer totalEventCount() {
        return cursor.scalar("totalEventCount", LeafType.INT);
    }
}
