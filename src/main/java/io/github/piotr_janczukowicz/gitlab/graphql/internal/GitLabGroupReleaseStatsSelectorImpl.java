package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupReleaseStatsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabGroupReleaseStatsSelectorImpl implements GitLabGroupReleaseStatsSelector {

    private final Cursor cursor;

    GitLabGroupReleaseStatsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer releasesCount() {
        return cursor.scalar("releasesCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer releasesPercentage() {
        return cursor.scalar("releasesPercentage", LeafType.INT);
    }
}
