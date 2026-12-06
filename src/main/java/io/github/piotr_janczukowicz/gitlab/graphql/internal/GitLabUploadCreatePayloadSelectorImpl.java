package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFileUploadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUploadCreatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUploadCreatePayloadSelectorImpl implements GitLabUploadCreatePayloadSelector {

    private final Cursor cursor;

    GitLabUploadCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String alt() {
        return cursor.scalar("alt", LeafType.STRING);
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public @Nullable String fullPath() {
        return cursor.scalar("fullPath", LeafType.STRING);
    }

    @Override
    public @Nullable String markdown() {
        return cursor.scalar("markdown", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R upload(final Function<GitLabFileUploadSelector, R> selection) {
        return cursor.object("upload", child -> selection.apply(new GitLabFileUploadSelectorImpl(child)));
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
