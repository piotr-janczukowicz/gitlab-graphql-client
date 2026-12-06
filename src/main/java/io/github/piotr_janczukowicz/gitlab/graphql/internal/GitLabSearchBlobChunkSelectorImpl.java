package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchBlobChunkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchBlobLineSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSearchBlobChunkSelectorImpl implements GitLabSearchBlobChunkSelector {

    private final Cursor cursor;

    GitLabSearchBlobChunkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> lines(final Function<GitLabSearchBlobLineSelector, R> selection) {
        return cursor.list("lines", child -> selection.apply(new GitLabSearchBlobLineSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer matchCountInChunk() {
        return cursor.scalar("matchCountInChunk", LeafType.INT);
    }
}
