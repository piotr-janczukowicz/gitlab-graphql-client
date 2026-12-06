package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIdeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabIdeSelectorImpl implements GitLabIdeSelector {

    private final Cursor cursor;

    GitLabIdeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean codeSuggestionsEnabled() {
        return cursor.requiredScalar("codeSuggestionsEnabled", LeafType.BOOLEAN);
    }
}
