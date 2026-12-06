package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFeatureDiscoveryUserMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabFeatureDiscoveryUserMetricsSelectorImpl implements GitLabFeatureDiscoveryUserMetricsSelector {

    private final Cursor cursor;

    GitLabFeatureDiscoveryUserMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable LocalDate lastDuoActivityOn() {
        return cursor.scalar("lastDuoActivityOn", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable Integer resolveFeatureDiscoverySearchEventCount() {
        return cursor.scalar("resolveFeatureDiscoverySearchEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer totalEventCount() {
        return cursor.scalar("totalEventCount", LeafType.INT);
    }
}
