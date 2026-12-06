package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledResourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabCiCatalogBundledResourceSelectorImpl implements GitLabCiCatalogBundledResourceSelector {

    private final Cursor cursor;

    GitLabCiCatalogBundledResourceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String fullPath() {
        return cursor.scalar("fullPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant latestReleasedAt() {
        return cursor.scalar("latestReleasedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String latestVersionName() {
        return cursor.scalar("latestVersionName", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String serverFqdn() {
        return cursor.scalar("serverFqdn", LeafType.STRING);
    }
}
