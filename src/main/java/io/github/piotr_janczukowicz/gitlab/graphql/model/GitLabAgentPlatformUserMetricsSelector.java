package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAgentPlatformUserMetricsSelector {

    @Nullable Integer agentPlatformSessionCreatedEventCount();

    @Nullable Integer agentPlatformSessionDroppedEventCount();

    @Nullable Integer agentPlatformSessionFinishedEventCount();

    @Nullable Integer agentPlatformSessionInputRequiredEventCount();

    @Nullable Integer agentPlatformSessionResumedEventCount();

    @Nullable Integer agentPlatformSessionStartedEventCount();

    @Nullable Integer agentPlatformSessionStoppedEventCount();

    @Nullable Integer clickDuoAgenticSubscriptionExpiredLearnMoreEventCount();

    @Nullable Integer clickDuoAgenticSubscriptionExpiredUpgradeEventCount();

    @Nullable LocalDate lastDuoActivityOn();

    @Nullable Integer totalEventCount();

    @Nullable Integer viewDuoAgenticSubscriptionExpiredEmptyStateEventCount();
}
