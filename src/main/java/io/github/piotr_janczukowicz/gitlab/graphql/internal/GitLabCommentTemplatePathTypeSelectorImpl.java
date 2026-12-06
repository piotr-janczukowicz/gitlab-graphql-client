package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommentTemplatePathTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabCommentTemplatePathTypeSelectorImpl implements GitLabCommentTemplatePathTypeSelector {

    private final Cursor cursor;

    GitLabCommentTemplatePathTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String href() {
        return cursor.requiredScalar("href", LeafType.STRING);
    }

    @Override
    public String text() {
        return cursor.requiredScalar("text", LeafType.STRING);
    }
}
