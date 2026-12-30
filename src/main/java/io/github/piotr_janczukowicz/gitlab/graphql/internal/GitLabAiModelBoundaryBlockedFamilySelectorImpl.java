package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockedFamilySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiModelBoundaryBlockedFamilySelectorImpl implements GitLabAiModelBoundaryBlockedFamilySelector {

    private final Cursor cursor;

    GitLabAiModelBoundaryBlockedFamilySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String family() {
        return cursor.requiredScalar("family", LeafType.STRING);
    }

    @Override
    public String setBy() {
        return cursor.requiredScalar("setBy", LeafType.STRING);
    }
}
