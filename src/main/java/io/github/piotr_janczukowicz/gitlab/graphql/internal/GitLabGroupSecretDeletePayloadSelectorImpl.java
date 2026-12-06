package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupSecretDeletePayloadSelectorImpl implements GitLabGroupSecretDeletePayloadSelector {

    private final Cursor cursor;

    GitLabGroupSecretDeletePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R groupSecret(
            final Function<GitLabGroupSecretSelector, R> selection) {
        return cursor.object("groupSecret", child -> selection.apply(new GitLabGroupSecretSelectorImpl(child)));
    }
}
