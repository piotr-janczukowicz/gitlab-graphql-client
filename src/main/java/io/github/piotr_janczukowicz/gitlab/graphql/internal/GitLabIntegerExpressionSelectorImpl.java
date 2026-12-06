package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIntegerExpressionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabIntegerExpressionSelectorImpl implements GitLabIntegerExpressionSelector {

    private final Cursor cursor;

    GitLabIntegerExpressionSelectorImpl(final Cursor cursor) {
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
    public int value() {
        return cursor.requiredScalar("value", LeafType.INT);
    }
}
