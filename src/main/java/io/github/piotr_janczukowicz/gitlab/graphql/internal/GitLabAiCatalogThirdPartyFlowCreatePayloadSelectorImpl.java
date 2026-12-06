package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogThirdPartyFlowCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogThirdPartyFlowSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogThirdPartyFlowCreatePayloadSelectorImpl
        implements GitLabAiCatalogThirdPartyFlowCreatePayloadSelector {

    private final Cursor cursor;

    GitLabAiCatalogThirdPartyFlowCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R item(
            final Function<GitLabAiCatalogThirdPartyFlowSelector, R> selection) {
        return cursor.object("item", child -> selection.apply(new GitLabAiCatalogThirdPartyFlowSelectorImpl(child)));
    }
}
