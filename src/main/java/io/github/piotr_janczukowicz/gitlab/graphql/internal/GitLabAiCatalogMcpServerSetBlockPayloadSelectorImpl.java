package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerSetBlockPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogMcpServerSetBlockPayloadSelectorImpl
        implements GitLabAiCatalogMcpServerSetBlockPayloadSelector {

    private final Cursor cursor;

    GitLabAiCatalogMcpServerSetBlockPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mcpServer(
            final Function<GitLabAiCatalogMcpServerSelector, R> selection) {
        return cursor.object("mcpServer", child -> selection.apply(new GitLabAiCatalogMcpServerSelectorImpl(child)));
    }
}
