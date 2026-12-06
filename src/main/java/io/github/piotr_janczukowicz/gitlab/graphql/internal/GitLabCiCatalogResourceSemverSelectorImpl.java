package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceSemverSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCiCatalogResourceSemverSelectorImpl implements GitLabCiCatalogResourceSemverSelector {

    private final Cursor cursor;

    GitLabCiCatalogResourceSemverSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer major() {
        return cursor.scalar("major", LeafType.INT);
    }

    @Override
    public @Nullable Integer minor() {
        return cursor.scalar("minor", LeafType.INT);
    }

    @Override
    public @Nullable Integer patch() {
        return cursor.scalar("patch", LeafType.INT);
    }
}
