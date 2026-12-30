package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUserMemorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitLabAiUserMemorySelectorImpl implements GitLabAiUserMemorySelector {

    private final Cursor cursor;

    GitLabAiUserMemorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String content() {
        return cursor.requiredScalar("content", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String version() {
        return cursor.requiredScalar("version", LeafType.STRING);
    }
}
