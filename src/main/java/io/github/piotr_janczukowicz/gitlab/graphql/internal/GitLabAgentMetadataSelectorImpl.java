package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAgentMetadataSelectorImpl implements GitLabAgentMetadataSelector {

    private final Cursor cursor;

    GitLabAgentMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String commit() {
        return cursor.scalar("commit", LeafType.STRING);
    }

    @Override
    public @Nullable String podName() {
        return cursor.scalar("podName", LeafType.STRING);
    }

    @Override
    public @Nullable String podNamespace() {
        return cursor.scalar("podNamespace", LeafType.STRING);
    }

    @Override
    public @Nullable String version() {
        return cursor.scalar("version", LeafType.STRING);
    }
}
