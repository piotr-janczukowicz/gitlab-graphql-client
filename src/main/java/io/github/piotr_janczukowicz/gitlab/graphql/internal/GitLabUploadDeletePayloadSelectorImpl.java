package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFileUploadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUploadDeletePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUploadDeletePayloadSelectorImpl implements GitLabUploadDeletePayloadSelector {

    private final Cursor cursor;

    GitLabUploadDeletePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public <R extends @Nullable Object> @Nullable R upload(final Function<GitLabFileUploadSelector, R> selection) {
        return cursor.object("upload", child -> selection.apply(new GitLabFileUploadSelectorImpl(child)));
    }
}
