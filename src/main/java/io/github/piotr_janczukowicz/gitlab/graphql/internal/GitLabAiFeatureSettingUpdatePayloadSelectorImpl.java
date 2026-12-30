package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFeatureSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFeatureSettingUpdatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionErrorCode;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiFeatureSettingUpdatePayloadSelectorImpl implements GitLabAiFeatureSettingUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabAiFeatureSettingUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> aiFeatureSettings(
            final Function<GitLabAiFeatureSettingSelector, R> selection) {
        return cursor.requiredList(
                "aiFeatureSettings", child -> selection.apply(new GitLabAiFeatureSettingSelectorImpl(child)));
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
