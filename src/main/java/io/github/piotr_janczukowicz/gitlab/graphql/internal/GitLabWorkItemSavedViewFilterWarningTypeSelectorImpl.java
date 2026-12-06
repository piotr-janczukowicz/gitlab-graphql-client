package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSavedViewFilterWarningTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabWorkItemSavedViewFilterWarningTypeSelectorImpl
        implements GitLabWorkItemSavedViewFilterWarningTypeSelector {

    private final Cursor cursor;

    GitLabWorkItemSavedViewFilterWarningTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String field() {
        return cursor.requiredScalar("field", LeafType.STRING);
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }
}
