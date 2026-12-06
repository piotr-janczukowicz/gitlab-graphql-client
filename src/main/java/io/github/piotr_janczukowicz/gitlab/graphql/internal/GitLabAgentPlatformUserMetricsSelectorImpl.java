package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformUserMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabAgentPlatformUserMetricsSelectorImpl implements GitLabAgentPlatformUserMetricsSelector {

    private final Cursor cursor;

    GitLabAgentPlatformUserMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer agentPlatformSessionCreatedEventCount() {
        return cursor.scalar("agentPlatformSessionCreatedEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer agentPlatformSessionDroppedEventCount() {
        return cursor.scalar("agentPlatformSessionDroppedEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer agentPlatformSessionFinishedEventCount() {
        return cursor.scalar("agentPlatformSessionFinishedEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer agentPlatformSessionInputRequiredEventCount() {
        return cursor.scalar("agentPlatformSessionInputRequiredEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer agentPlatformSessionResumedEventCount() {
        return cursor.scalar("agentPlatformSessionResumedEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer agentPlatformSessionStartedEventCount() {
        return cursor.scalar("agentPlatformSessionStartedEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer agentPlatformSessionStoppedEventCount() {
        return cursor.scalar("agentPlatformSessionStoppedEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer clickDuoAgenticSubscriptionExpiredLearnMoreEventCount() {
        return cursor.scalar("clickDuoAgenticSubscriptionExpiredLearnMoreEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer clickDuoAgenticSubscriptionExpiredUpgradeEventCount() {
        return cursor.scalar("clickDuoAgenticSubscriptionExpiredUpgradeEventCount", LeafType.INT);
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
    public @Nullable Integer viewDuoAgenticSubscriptionExpiredEmptyStateEventCount() {
        return cursor.scalar("viewDuoAgenticSubscriptionExpiredEmptyStateEventCount", LeafType.INT);
    }
}
