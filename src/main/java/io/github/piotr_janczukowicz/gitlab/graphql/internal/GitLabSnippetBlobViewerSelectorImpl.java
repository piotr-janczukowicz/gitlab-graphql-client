package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlobViewersType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetBlobViewerSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabSnippetBlobViewerSelectorImpl implements GitLabSnippetBlobViewerSelector {

    private final Cursor cursor;

    GitLabSnippetBlobViewerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean collapsed() {
        return cursor.requiredScalar("collapsed", LeafType.BOOLEAN);
    }

    @Override
    public String fileType() {
        return cursor.requiredScalar("fileType", LeafType.STRING);
    }

    @Override
    public boolean loadAsync() {
        return cursor.requiredScalar("loadAsync", LeafType.BOOLEAN);
    }

    @Override
    public String loadingPartialName() {
        return cursor.requiredScalar("loadingPartialName", LeafType.STRING);
    }

    @Override
    public @Nullable String renderError() {
        return cursor.scalar("renderError", LeafType.STRING);
    }

    @Override
    public boolean tooLarge() {
        return cursor.requiredScalar("tooLarge", LeafType.BOOLEAN);
    }

    @Override
    public GitLabBlobViewersType type() {
        return cursor.requiredScalar("type", LeafType.ofEnum(GitLabBlobViewersType::of, GitLabBlobViewersType.RICH));
    }
}
