package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicHealthStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabEpicHealthStatusSelectorImpl implements GitLabEpicHealthStatusSelector {

    private final Cursor cursor;

    GitLabEpicHealthStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer issuesAtRisk() {
        return cursor.scalar("issuesAtRisk", LeafType.INT);
    }

    @Override
    public @Nullable Integer issuesNeedingAttention() {
        return cursor.scalar("issuesNeedingAttention", LeafType.INT);
    }

    @Override
    public @Nullable Integer issuesOnTrack() {
        return cursor.scalar("issuesOnTrack", LeafType.INT);
    }
}
