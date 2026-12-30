package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockedProviderSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiModelBoundaryBlockedProviderSelectorImpl implements GitLabAiModelBoundaryBlockedProviderSelector {

    private final Cursor cursor;

    GitLabAiModelBoundaryBlockedProviderSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String provider() {
        return cursor.requiredScalar("provider", LeafType.STRING);
    }

    @Override
    public String setBy() {
        return cursor.requiredScalar("setBy", LeafType.STRING);
    }
}
