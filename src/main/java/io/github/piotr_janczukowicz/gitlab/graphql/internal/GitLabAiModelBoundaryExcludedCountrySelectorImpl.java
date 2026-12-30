package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryExcludedCountrySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiModelBoundaryExcludedCountrySelectorImpl implements GitLabAiModelBoundaryExcludedCountrySelector {

    private final Cursor cursor;

    GitLabAiModelBoundaryExcludedCountrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String country() {
        return cursor.requiredScalar("country", LeafType.STRING);
    }

    @Override
    public String setBy() {
        return cursor.requiredScalar("setBy", LeafType.STRING);
    }
}
