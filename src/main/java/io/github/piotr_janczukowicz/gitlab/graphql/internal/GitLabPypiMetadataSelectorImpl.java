package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPypiMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabPypiMetadataSelectorImpl implements GitLabPypiMetadataSelector {

    private final Cursor cursor;

    GitLabPypiMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String authorEmail() {
        return cursor.scalar("authorEmail", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionContentType() {
        return cursor.scalar("descriptionContentType", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String keywords() {
        return cursor.scalar("keywords", LeafType.STRING);
    }

    @Override
    public @Nullable String metadataVersion() {
        return cursor.scalar("metadataVersion", LeafType.STRING);
    }

    @Override
    public @Nullable String requiredPython() {
        return cursor.scalar("requiredPython", LeafType.STRING);
    }

    @Override
    public @Nullable String summary() {
        return cursor.scalar("summary", LeafType.STRING);
    }
}
