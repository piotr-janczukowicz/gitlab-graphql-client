package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBulkRunnerDeletePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabBulkRunnerDeletePayloadSelectorImpl implements GitLabBulkRunnerDeletePayloadSelector {

    private final Cursor cursor;

    GitLabBulkRunnerDeletePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable Integer deletedCount() {
        return cursor.scalar("deletedCount", LeafType.INT);
    }

    @Override
    public List<String> deletedIds() {
        return cursor.scalarList("deletedIds", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
