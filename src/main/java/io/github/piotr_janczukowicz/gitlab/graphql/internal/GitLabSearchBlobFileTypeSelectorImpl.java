package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchBlobChunkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchBlobFileTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSearchBlobFileTypeSelectorImpl implements GitLabSearchBlobFileTypeSelector {

    private final Cursor cursor;

    GitLabSearchBlobFileTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String blameUrl() {
        return cursor.scalar("blameUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> chunks(final Function<GitLabSearchBlobChunkSelector, R> selection) {
        return cursor.list("chunks", child -> selection.apply(new GitLabSearchBlobChunkSelectorImpl(child)));
    }

    @Override
    public @Nullable String fileUrl() {
        return cursor.scalar("fileUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String language() {
        return cursor.scalar("language", LeafType.STRING);
    }

    @Override
    public @Nullable Integer matchCount() {
        return cursor.scalar("matchCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer matchCountTotal() {
        return cursor.scalar("matchCountTotal", LeafType.INT);
    }

    @Override
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable String projectPath() {
        return cursor.scalar("projectPath", LeafType.STRING);
    }
}
