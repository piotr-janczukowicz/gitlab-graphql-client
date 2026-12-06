package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicUserPreferencesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabBoardEpicUserPreferencesSelectorImpl implements GitLabBoardEpicUserPreferencesSelector {

    private final Cursor cursor;

    GitLabBoardEpicUserPreferencesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean collapsed() {
        return cursor.requiredScalar("collapsed", LeafType.BOOLEAN);
    }
}
