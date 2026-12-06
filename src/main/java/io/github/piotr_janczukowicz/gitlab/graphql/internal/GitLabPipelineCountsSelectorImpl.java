package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineCountsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineCountsSelectorImpl implements GitLabPipelineCountsSelector {

    private final Cursor cursor;

    GitLabPipelineCountsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer all() {
        return cursor.scalar("all", LeafType.INT);
    }

    @Override
    public @Nullable Integer finished() {
        return cursor.scalar("finished", LeafType.INT);
    }

    @Override
    public @Nullable Integer pending() {
        return cursor.scalar("pending", LeafType.INT);
    }

    @Override
    public @Nullable Integer running() {
        return cursor.scalar("running", LeafType.INT);
    }
}
