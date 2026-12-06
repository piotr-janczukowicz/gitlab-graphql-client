package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMetricsDashboardAnnotationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabMetricsDashboardAnnotationSelectorImpl implements GitLabMetricsDashboardAnnotationSelector {

    private final Cursor cursor;

    GitLabMetricsDashboardAnnotationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable Instant endingAt() {
        return cursor.scalar("endingAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String panelId() {
        return cursor.scalar("panelId", LeafType.STRING);
    }

    @Override
    public @Nullable Instant startingAt() {
        return cursor.scalar("startingAt", LeafType.INSTANT);
    }
}
