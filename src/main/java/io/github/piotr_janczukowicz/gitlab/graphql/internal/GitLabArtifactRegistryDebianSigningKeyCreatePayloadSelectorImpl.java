package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSigningKeySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryDebianSigningKeyCreatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryDebianSigningKeyCreatePayloadSelectorImpl
        implements GitLabArtifactRegistryDebianSigningKeyCreatePayloadSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryDebianSigningKeyCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R signingKey(
            final Function<GitLabArtifactCentralDebianSigningKeySelector, R> selection) {
        return cursor.object(
                "signingKey", child -> selection.apply(new GitLabArtifactCentralDebianSigningKeySelectorImpl(child)));
    }
}
