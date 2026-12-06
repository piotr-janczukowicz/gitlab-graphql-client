package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSecretDeletePayloadSelectorImpl implements GitLabProjectSecretDeletePayloadSelector {

    private final Cursor cursor;

    GitLabProjectSecretDeletePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R projectSecret(
            final Function<GitLabProjectSecretSelector, R> selection) {
        return cursor.object("projectSecret", child -> selection.apply(new GitLabProjectSecretSelectorImpl(child)));
    }
}
