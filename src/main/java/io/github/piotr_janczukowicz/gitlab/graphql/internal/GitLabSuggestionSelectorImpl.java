package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSuggestionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabSuggestionSelectorImpl implements GitLabSuggestionSelector {

    private final Cursor cursor;

    GitLabSuggestionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean applied() {
        return cursor.requiredScalar("applied", LeafType.BOOLEAN);
    }

    @Override
    public String fromContent() {
        return cursor.requiredScalar("fromContent", LeafType.STRING);
    }

    @Override
    public int fromLine() {
        return cursor.requiredScalar("fromLine", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String toContent() {
        return cursor.requiredScalar("toContent", LeafType.STRING);
    }

    @Override
    public int toLine() {
        return cursor.requiredScalar("toLine", LeafType.INT);
    }
}
