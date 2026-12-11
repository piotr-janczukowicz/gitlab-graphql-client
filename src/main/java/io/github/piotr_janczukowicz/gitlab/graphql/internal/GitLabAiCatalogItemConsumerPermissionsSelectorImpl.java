package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiCatalogItemConsumerPermissionsSelectorImpl
        implements GitLabAiCatalogItemConsumerPermissionsSelector {

    private final Cursor cursor;

    GitLabAiCatalogItemConsumerPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminAiCatalogItemConsumer() {
        return cursor.requiredScalar("adminAiCatalogItemConsumer", LeafType.BOOLEAN);
    }

    @Override
    public boolean executeAiCatalogItem() {
        return cursor.requiredScalar("executeAiCatalogItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean readAiCatalogItemConsumer() {
        return cursor.requiredScalar("readAiCatalogItemConsumer", LeafType.BOOLEAN);
    }

    @Override
    public boolean readAiCatalogItemConsumerVariable() {
        return cursor.requiredScalar("readAiCatalogItemConsumerVariable", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateAiCatalogItemConsumerVariable() {
        return cursor.requiredScalar("updateAiCatalogItemConsumerVariable", LeafType.BOOLEAN);
    }
}
