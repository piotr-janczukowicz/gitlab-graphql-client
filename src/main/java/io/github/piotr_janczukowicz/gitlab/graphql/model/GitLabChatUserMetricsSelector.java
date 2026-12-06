package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabChatUserMetricsSelector {

    @Nullable Integer completeDuoChatResponseEventCount();

    @Nullable LocalDate lastDuoActivityOn();

    @Nullable Integer reportDuoChatTokenUsageEventCount();

    @Nullable Integer requestDuoChatResponseEventCount();

    @Nullable Integer toolFailedDuoChatEventCount();

    @Nullable Integer toolSucceededDuoChatEventCount();

    @Nullable Integer totalEventCount();
}
