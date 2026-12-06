package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeleteJobsResponseSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDeleteJobsResponseSelectorImpl implements GitLabDeleteJobsResponseSelector {

    private final Cursor cursor;

    GitLabDeleteJobsResponseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean completed() {
        return cursor.scalar("completed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer deletedJobs() {
        return cursor.scalar("deletedJobs", LeafType.INT);
    }

    @Override
    public @Nullable Integer queueSize() {
        return cursor.scalar("queueSize", LeafType.INT);
    }
}
