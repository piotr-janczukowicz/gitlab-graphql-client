package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetBlobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetBlobViewerSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSnippetBlobSelectorImpl implements GitLabSnippetBlobSelector {

    private final Cursor cursor;

    GitLabSnippetBlobSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean binary() {
        return cursor.requiredScalar("binary", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String externalStorage() {
        return cursor.scalar("externalStorage", LeafType.STRING);
    }

    @Override
    public @Nullable String mode() {
        return cursor.scalar("mode", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable String plainData() {
        return cursor.scalar("plainData", LeafType.STRING);
    }

    @Override
    public String rawPath() {
        return cursor.requiredScalar("rawPath", LeafType.STRING);
    }

    @Override
    public @Nullable String rawPlainData() {
        return cursor.scalar("rawPlainData", LeafType.STRING);
    }

    @Override
    public boolean renderedAsText() {
        return cursor.requiredScalar("renderedAsText", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String richData() {
        return cursor.scalar("richData", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R richViewer(
            final Function<GitLabSnippetBlobViewerSelector, R> selection) {
        return cursor.object("richViewer", child -> selection.apply(new GitLabSnippetBlobViewerSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R simpleViewer(final Function<GitLabSnippetBlobViewerSelector, R> selection) {
        return cursor.requiredObject(
                "simpleViewer", child -> selection.apply(new GitLabSnippetBlobViewerSelectorImpl(child)));
    }

    @Override
    public int size() {
        return cursor.requiredScalar("size", LeafType.INT);
    }
}
