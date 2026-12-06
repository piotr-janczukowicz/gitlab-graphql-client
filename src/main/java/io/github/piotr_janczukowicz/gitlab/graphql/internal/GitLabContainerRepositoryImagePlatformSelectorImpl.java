package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryImagePlatformSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabContainerRepositoryImagePlatformSelectorImpl
        implements GitLabContainerRepositoryImagePlatformSelector {

    private final Cursor cursor;

    GitLabContainerRepositoryImagePlatformSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String architecture() {
        return cursor.scalar("architecture", LeafType.STRING);
    }

    @Override
    public @Nullable String os() {
        return cursor.scalar("os", LeafType.STRING);
    }

    @Override
    public @Nullable String osVersion() {
        return cursor.scalar("osVersion", LeafType.STRING);
    }

    @Override
    public @Nullable String variant() {
        return cursor.scalar("variant", LeafType.STRING);
    }
}
