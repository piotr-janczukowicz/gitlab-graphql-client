package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFixPipelineUserMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabFixPipelineUserMetricsSelectorImpl implements GitLabFixPipelineUserMetricsSelector {

    private final Cursor cursor;

    GitLabFixPipelineUserMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer fixPipelineSuggestionAppliedEventCount() {
        return cursor.scalar("fixPipelineSuggestionAppliedEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer fixPipelineSuggestionPostedEventCount() {
        return cursor.scalar("fixPipelineSuggestionPostedEventCount", LeafType.INT);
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
