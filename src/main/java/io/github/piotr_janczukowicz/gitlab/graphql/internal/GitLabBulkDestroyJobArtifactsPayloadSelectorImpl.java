package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBulkDestroyJobArtifactsPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabBulkDestroyJobArtifactsPayloadSelectorImpl implements GitLabBulkDestroyJobArtifactsPayloadSelector {

    private final Cursor cursor;

    GitLabBulkDestroyJobArtifactsPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable Integer destroyedCount() {
        return cursor.scalar("destroyedCount", LeafType.INT);
    }

    @Override
    public List<String> destroyedIds() {
        return cursor.scalarList("destroyedIds", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
