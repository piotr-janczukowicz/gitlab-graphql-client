package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSoftwareFactoryUpdateSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiCatalogSoftwareFactoryUpdateSelectorImpl implements GitLabAiCatalogSoftwareFactoryUpdateSelector {

    private final Cursor cursor;

    GitLabAiCatalogSoftwareFactoryUpdateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean newerVersionAvailable() {
        return cursor.requiredScalar("newerVersionAvailable", LeafType.BOOLEAN);
    }
}
