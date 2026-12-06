package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionAllowListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionNamespaceModelAllowlistUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiModelSelectionNamespaceModelAllowlistUpdatePayloadSelectorImpl
        implements GitLabAiModelSelectionNamespaceModelAllowlistUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabAiModelSelectionNamespaceModelAllowlistUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R allowList(
            final Function<GitLabAiModelSelectionAllowListSelector, R> selection) {
        return cursor.object(
                "allowList", child -> selection.apply(new GitLabAiModelSelectionAllowListSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
