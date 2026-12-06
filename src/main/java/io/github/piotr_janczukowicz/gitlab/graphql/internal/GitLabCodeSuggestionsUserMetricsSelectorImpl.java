package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeSuggestionsUserMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabCodeSuggestionsUserMetricsSelectorImpl implements GitLabCodeSuggestionsUserMetricsSelector {

    private final Cursor cursor;

    GitLabCodeSuggestionsUserMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer codeSuggestionAcceptedInIdeEventCount() {
        return cursor.scalar("codeSuggestionAcceptedInIdeEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer codeSuggestionDirectAccessTokenRefreshEventCount() {
        return cursor.scalar("codeSuggestionDirectAccessTokenRefreshEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer codeSuggestionRejectedInIdeEventCount() {
        return cursor.scalar("codeSuggestionRejectedInIdeEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer codeSuggestionShownInIdeEventCount() {
        return cursor.scalar("codeSuggestionShownInIdeEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer codeSuggestionsRequestedEventCount() {
        return cursor.scalar("codeSuggestionsRequestedEventCount", LeafType.INT);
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
