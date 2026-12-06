package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessagingUserMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabDuoMessagingUserMetricsSelectorImpl implements GitLabDuoMessagingUserMetricsSelector {

    private final Cursor cursor;

    GitLabDuoMessagingUserMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer aiDuoMessagingFeedbackSubmittedEventCount() {
        return cursor.scalar("aiDuoMessagingFeedbackSubmittedEventCount", LeafType.INT);
    }

    @Override
    public @Nullable LocalDate lastDuoActivityOn() {
        return cursor.scalar("lastDuoActivityOn", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable Integer totalEventCount() {
        return cursor.scalar("totalEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer triggerSlackDuoEventCount() {
        return cursor.scalar("triggerSlackDuoEventCount", LeafType.INT);
    }
}
