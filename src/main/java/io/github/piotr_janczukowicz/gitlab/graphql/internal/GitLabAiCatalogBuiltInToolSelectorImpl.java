package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogBuiltInToolSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiCatalogBuiltInToolSelectorImpl implements GitLabAiCatalogBuiltInToolSelector {

    private final Cursor cursor;

    GitLabAiCatalogBuiltInToolSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }
}
