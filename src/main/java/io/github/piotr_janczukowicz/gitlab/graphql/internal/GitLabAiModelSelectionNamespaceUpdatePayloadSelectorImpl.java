package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionErrorCode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionNamespaceFeatureSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionNamespaceUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiModelSelectionNamespaceUpdatePayloadSelectorImpl
        implements GitLabAiModelSelectionNamespaceUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabAiModelSelectionNamespaceUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> aiFeatureSettings(
            final Function<GitLabAiModelSelectionNamespaceFeatureSettingSelector, R> selection) {
        return cursor.requiredList(
                "aiFeatureSettings",
                child -> selection.apply(new GitLabAiModelSelectionNamespaceFeatureSettingSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<GitLabAiModelSelectionErrorCode> errorCodes() {
        return cursor.requiredScalarList(
                "errorCodes",
                LeafType.ofEnum(
                        GitLabAiModelSelectionErrorCode::of, GitLabAiModelSelectionErrorCode.MODEL_REQUIRES_CREDITS));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
