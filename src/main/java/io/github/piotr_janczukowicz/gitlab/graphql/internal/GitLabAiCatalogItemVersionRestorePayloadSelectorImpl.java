package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVersionRestorePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogItemVersionRestorePayloadSelectorImpl
        implements GitLabAiCatalogItemVersionRestorePayloadSelector {

    private final Cursor cursor;

    GitLabAiCatalogItemVersionRestorePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R itemVersion(
            final Function<GitLabAiCatalogItemVersionSelector, R> selection) {
        return cursor.object(
                "itemVersion", child -> selection.apply(new GitLabAiCatalogItemVersionSelectorImpl(child)));
    }
}
