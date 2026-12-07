package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmSigningKeySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmSigningKeySetDefaultPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryRpmSigningKeySetDefaultPayloadSelectorImpl
        implements GitLabArtifactRegistryRpmSigningKeySetDefaultPayloadSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryRpmSigningKeySetDefaultPayloadSelectorImpl(final Cursor cursor) {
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
            final Function<GitLabArtifactRegistryRpmSigningKeySelector, R> selection) {
        return cursor.object(
                "signingKey", child -> selection.apply(new GitLabArtifactRegistryRpmSigningKeySelectorImpl(child)));
    }
}
