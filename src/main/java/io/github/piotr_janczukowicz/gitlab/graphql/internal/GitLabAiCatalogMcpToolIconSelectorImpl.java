package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpToolIconSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogMcpToolIconSelectorImpl implements GitLabAiCatalogMcpToolIconSelector {

    private final Cursor cursor;

    GitLabAiCatalogMcpToolIconSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String mimeType() {
        return cursor.requiredScalar("mimeType", LeafType.STRING);
    }

    @Override
    public String src() {
        return cursor.requiredScalar("src", LeafType.STRING);
    }

    @Override
    public @Nullable String theme() {
        return cursor.scalar("theme", LeafType.STRING);
    }
}
