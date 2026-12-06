package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabAggregationStatusSelectorImpl implements GitLabAggregationStatusSelector {

    private final Cursor cursor;

    GitLabAggregationStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant estimatedNextUpdateAt() {
        return cursor.scalar("estimatedNextUpdateAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant lastUpdateAt() {
        return cursor.scalar("lastUpdateAt", LeafType.INSTANT);
    }
}
