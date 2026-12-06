package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDoraMetricSelectorImpl implements GitLabDoraMetricSelector {

    private final Cursor cursor;

    GitLabDoraMetricSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double changeFailureRate() {
        return cursor.scalar("changeFailureRate", LeafType.FLOAT);
    }

    @Override
    public @Nullable String date() {
        return cursor.scalar("date", LeafType.STRING);
    }

    @Override
    public @Nullable Double deploymentFrequency() {
        return cursor.scalar("deploymentFrequency", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double leadTimeForChanges() {
        return cursor.scalar("leadTimeForChanges", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double timeToRestoreService() {
        return cursor.scalar("timeToRestoreService", LeafType.FLOAT);
    }
}
