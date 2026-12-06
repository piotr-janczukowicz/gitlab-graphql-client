package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSquashOptionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabSquashOptionSelectorImpl implements GitLabSquashOptionSelector {

    private final Cursor cursor;

    GitLabSquashOptionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String helpText() {
        return cursor.requiredScalar("helpText", LeafType.STRING);
    }

    @Override
    public String option() {
        return cursor.requiredScalar("option", LeafType.STRING);
    }
}
