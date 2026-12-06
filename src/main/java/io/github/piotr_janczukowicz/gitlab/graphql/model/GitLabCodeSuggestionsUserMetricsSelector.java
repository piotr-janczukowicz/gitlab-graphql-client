package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCodeSuggestionsUserMetricsSelector {

    @Nullable Integer codeSuggestionAcceptedInIdeEventCount();

    @Nullable Integer codeSuggestionDirectAccessTokenRefreshEventCount();

    @Nullable Integer codeSuggestionRejectedInIdeEventCount();

    @Nullable Integer codeSuggestionShownInIdeEventCount();

    @Nullable Integer codeSuggestionsRequestedEventCount();

    @Nullable LocalDate lastDuoActivityOn();

    @Nullable Integer totalEventCount();
}
