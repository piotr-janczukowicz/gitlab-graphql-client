package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExternalIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabExternalIssueSelectorImpl implements GitLabExternalIssueSelector {

    private final Cursor cursor;

    GitLabExternalIssueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String externalTracker() {
        return cursor.scalar("externalTracker", LeafType.STRING);
    }

    @Override
    public @Nullable String relativeReference() {
        return cursor.scalar("relativeReference", LeafType.STRING);
    }

    @Override
    public @Nullable String status() {
        return cursor.scalar("status", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }
}
