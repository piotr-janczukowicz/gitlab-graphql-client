package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionAllowListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionNamespaceFeatureSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionOfferedModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiModelSelectionNamespaceFeatureSettingSelectorImpl
        implements GitLabAiModelSelectionNamespaceFeatureSettingSelector {

    private final Cursor cursor;

    GitLabAiModelSelectionNamespaceFeatureSettingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R allowList(
            final Function<GitLabAiModelSelectionAllowListSelector, R> selection) {
        return cursor.object(
                "allowList", child -> selection.apply(new GitLabAiModelSelectionAllowListSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R defaultModel(
            final Function<GitLabAiModelSelectionOfferedModelSelector, R> selection) {
        return cursor.object(
                "defaultModel", child -> selection.apply(new GitLabAiModelSelectionOfferedModelSelectorImpl(child)));
    }

    @Override
    public String feature() {
        return cursor.requiredScalar("feature", LeafType.STRING);
    }

    @Override
    public @Nullable String mainFeature() {
        return cursor.scalar("mainFeature", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R namespace(final Function<GitLabGroupSelector, R> selection) {
        return cursor.requiredObject("namespace", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> selectableModels(
            final Function<GitLabAiModelSelectionOfferedModelSelector, R> selection) {
        return cursor.requiredList(
                "selectableModels",
                child -> selection.apply(new GitLabAiModelSelectionOfferedModelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R selectedModel(
            final Function<GitLabAiModelSelectionOfferedModelSelector, R> selection) {
        return cursor.object(
                "selectedModel", child -> selection.apply(new GitLabAiModelSelectionOfferedModelSelectorImpl(child)));
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }
}
