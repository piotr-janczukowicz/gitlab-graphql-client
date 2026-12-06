package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionOfferedModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAvailableModelsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAvailableModelsSelectorImpl implements GitLabAvailableModelsSelector {

    private final Cursor cursor;

    GitLabAvailableModelsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R defaultModel(
            final Function<GitLabAiModelSelectionOfferedModelSelector, R> selection) {
        return cursor.object(
                "defaultModel", child -> selection.apply(new GitLabAiModelSelectionOfferedModelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pinnedModel(
            final Function<GitLabAiModelSelectionOfferedModelSelector, R> selection) {
        return cursor.object(
                "pinnedModel", child -> selection.apply(new GitLabAiModelSelectionOfferedModelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> selectableModels(
            final Function<GitLabAiModelSelectionOfferedModelSelector, R> selection) {
        return cursor.list(
                "selectableModels",
                child -> selection.apply(new GitLabAiModelSelectionOfferedModelSelectorImpl(child)));
    }
}
