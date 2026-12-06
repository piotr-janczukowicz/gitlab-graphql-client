package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamTestConnectionPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryUpstreamTestConnectionPayloadSelectorImpl
        implements GitLabArtifactRegistryUpstreamTestConnectionPayloadSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryUpstreamTestConnectionPayloadSelectorImpl(final Cursor cursor) {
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
    public @Nullable Integer httpStatus() {
        return cursor.scalar("httpStatus", LeafType.INT);
    }

    @Override
    public @Nullable Boolean passed() {
        return cursor.scalar("passed", LeafType.BOOLEAN);
    }
}
