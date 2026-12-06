package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpToolIconSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpToolSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogMcpToolSelectorImpl implements GitLabAiCatalogMcpToolSelector {

    private final Cursor cursor;

    GitLabAiCatalogMcpToolSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean beta() {
        return cursor.requiredScalar("beta", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> icons(final Function<GitLabAiCatalogMcpToolIconSelector, R> selection) {
        return cursor.requiredList(
                "icons", child -> selection.apply(new GitLabAiCatalogMcpToolIconSelectorImpl(child)));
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
