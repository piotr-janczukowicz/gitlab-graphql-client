package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenLegacyScopeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAccessTokenLegacyScopeSelectorImpl implements GitLabAccessTokenLegacyScopeSelector {

    private final Cursor cursor;

    GitLabAccessTokenLegacyScopeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String value() {
        return cursor.requiredScalar("value", LeafType.STRING);
    }
}
