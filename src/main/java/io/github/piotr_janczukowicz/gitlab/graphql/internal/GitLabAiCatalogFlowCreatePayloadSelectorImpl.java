package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogFlowCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogFlowSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogFlowCreatePayloadSelectorImpl implements GitLabAiCatalogFlowCreatePayloadSelector {

    private final Cursor cursor;

    GitLabAiCatalogFlowCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R item(final Function<GitLabAiCatalogFlowSelector, R> selection) {
        return cursor.object("item", child -> selection.apply(new GitLabAiCatalogFlowSelectorImpl(child)));
    }
}
