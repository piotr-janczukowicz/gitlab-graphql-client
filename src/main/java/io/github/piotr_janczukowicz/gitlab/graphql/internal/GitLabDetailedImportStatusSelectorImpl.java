package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedImportStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabDetailedImportStatusSelectorImpl implements GitLabDetailedImportStatusSelector {

    private final Cursor cursor;

    GitLabDetailedImportStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String lastError() {
        return cursor.scalar("lastError", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastSuccessfulUpdateAt() {
        return cursor.scalar("lastSuccessfulUpdateAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant lastUpdateAt() {
        return cursor.scalar("lastUpdateAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant lastUpdateStartedAt() {
        return cursor.scalar("lastUpdateStartedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String status() {
        return cursor.scalar("status", LeafType.STRING);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
