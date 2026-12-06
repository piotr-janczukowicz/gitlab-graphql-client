package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogItemConsumerCreatePayloadSelectorImpl
        implements GitLabAiCatalogItemConsumerCreatePayloadSelector {

    private final Cursor cursor;

    GitLabAiCatalogItemConsumerCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R itemConsumer(
            final Function<GitLabAiCatalogItemConsumerSelector, R> selection) {
        return cursor.object(
                "itemConsumer", child -> selection.apply(new GitLabAiCatalogItemConsumerSelectorImpl(child)));
    }

    @Override
    public List<String> warnings() {
        return cursor.requiredScalarList("warnings", LeafType.STRING);
    }
}
