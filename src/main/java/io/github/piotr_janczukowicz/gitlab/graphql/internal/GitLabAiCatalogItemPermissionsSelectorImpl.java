package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiCatalogItemPermissionsSelectorImpl implements GitLabAiCatalogItemPermissionsSelector {

    private final Cursor cursor;

    GitLabAiCatalogItemPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminAiCatalogItem() {
        return cursor.requiredScalar("adminAiCatalogItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean forceHardDeleteAiCatalogItem() {
        return cursor.requiredScalar("forceHardDeleteAiCatalogItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean readAiCatalogItem() {
        return cursor.requiredScalar("readAiCatalogItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean reportAiCatalogItem() {
        return cursor.requiredScalar("reportAiCatalogItem", LeafType.BOOLEAN);
    }
}
