package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockedModelSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiModelBoundaryBlockedModelSelectorImpl implements GitLabAiModelBoundaryBlockedModelSelector {

    private final Cursor cursor;

    GitLabAiModelBoundaryBlockedModelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String baseModel() {
        return cursor.requiredScalar("baseModel", LeafType.STRING);
    }

    @Override
    public GitLabAiModelBoundaryBlockReason reason() {
        return cursor.requiredScalar(
                "reason", LeafType.ofEnum(GitLabAiModelBoundaryBlockReason::of, GitLabAiModelBoundaryBlockReason.COST));
    }

    @Override
    public String setBy() {
        return cursor.requiredScalar("setBy", LeafType.STRING);
    }
}
