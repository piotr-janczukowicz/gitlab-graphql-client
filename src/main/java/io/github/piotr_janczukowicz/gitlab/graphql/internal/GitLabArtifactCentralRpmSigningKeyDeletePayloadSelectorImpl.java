package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSigningKeyDeletePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralRpmSigningKeyDeletePayloadSelectorImpl
        implements GitLabArtifactCentralRpmSigningKeyDeletePayloadSelector {

    private final Cursor cursor;

    GitLabArtifactCentralRpmSigningKeyDeletePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean deleted() {
        return cursor.scalar("deleted", LeafType.BOOLEAN);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
