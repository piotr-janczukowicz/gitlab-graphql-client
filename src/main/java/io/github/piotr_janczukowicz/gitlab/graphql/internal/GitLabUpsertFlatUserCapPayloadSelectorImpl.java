package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpsertFlatUserCapPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabUpsertFlatUserCapPayloadSelectorImpl implements GitLabUpsertFlatUserCapPayloadSelector {

    private final Cursor cursor;

    GitLabUpsertFlatUserCapPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable Double dailyCap() {
        return cursor.scalar("dailyCap", LeafType.FLOAT);
    }

    @Override
    public @Nullable Boolean dailyCapEnabled() {
        return cursor.scalar("dailyCapEnabled", LeafType.BOOLEAN);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public @Nullable Double flatUserCap() {
        return cursor.scalar("flatUserCap", LeafType.FLOAT);
    }

    @Override
    public @Nullable Boolean flatUserCapEnabled() {
        return cursor.scalar("flatUserCapEnabled", LeafType.BOOLEAN);
    }
}
