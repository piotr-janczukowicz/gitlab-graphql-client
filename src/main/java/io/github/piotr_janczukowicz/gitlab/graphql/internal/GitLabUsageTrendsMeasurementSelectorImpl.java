package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMeasurementIdentifier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUsageTrendsMeasurementSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabUsageTrendsMeasurementSelectorImpl implements GitLabUsageTrendsMeasurementSelector {

    private final Cursor cursor;

    GitLabUsageTrendsMeasurementSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public GitLabMeasurementIdentifier identifier() {
        return cursor.requiredScalar(
                "identifier", LeafType.ofEnum(GitLabMeasurementIdentifier::of, GitLabMeasurementIdentifier.PROJECTS));
    }

    @Override
    public @Nullable Instant recordedAt() {
        return cursor.scalar("recordedAt", LeafType.INSTANT);
    }
}
