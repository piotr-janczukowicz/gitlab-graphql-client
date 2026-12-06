package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoMessagingUserMetricsSelector {

    @Nullable Integer aiDuoMessagingFeedbackSubmittedEventCount();

    @Nullable LocalDate lastDuoActivityOn();

    @Nullable Integer totalEventCount();

    @Nullable Integer triggerSlackDuoEventCount();
}
