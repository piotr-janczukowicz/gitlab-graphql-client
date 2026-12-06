package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabStringExpressionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabStringExpressionSelectorImpl implements GitLabStringExpressionSelector {

    private final Cursor cursor;

    GitLabStringExpressionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String field() {
        return cursor.requiredScalar("field", LeafType.STRING);
    }

    @Override
    public String operator() {
        return cursor.requiredScalar("operator", LeafType.STRING);
    }

    @Override
    public String value() {
        return cursor.requiredScalar("value", LeafType.STRING);
    }
}
