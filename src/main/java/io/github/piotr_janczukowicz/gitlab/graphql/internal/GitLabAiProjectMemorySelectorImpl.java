package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiProjectMemorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitLabAiProjectMemorySelectorImpl implements GitLabAiProjectMemorySelector {

    private final Cursor cursor;

    GitLabAiProjectMemorySelectorImpl(final Cursor cursor) {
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
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String summary() {
        return cursor.requiredScalar("summary", LeafType.STRING);
    }
}
