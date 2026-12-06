package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueueingHistoryTimeSeriesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabQueueingHistoryTimeSeriesSelectorImpl implements GitLabQueueingHistoryTimeSeriesSelector {

    private final Cursor cursor;

    GitLabQueueingHistoryTimeSeriesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double p50() {
        return cursor.scalar("p50", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double p75() {
        return cursor.scalar("p75", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double p90() {
        return cursor.scalar("p90", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double p95() {
        return cursor.scalar("p95", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double p99() {
        return cursor.scalar("p99", LeafType.FLOAT);
    }

    @Override
    public Instant time() {
        return cursor.requiredScalar("time", LeafType.INSTANT);
    }
}
