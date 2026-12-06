package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPagePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabWikiPagePermissionsSelectorImpl implements GitLabWikiPagePermissionsSelector {

    private final Cursor cursor;

    GitLabWikiPagePermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean awardEmoji() {
        return cursor.requiredScalar("awardEmoji", LeafType.BOOLEAN);
    }

    @Override
    public boolean createNote() {
        return cursor.requiredScalar("createNote", LeafType.BOOLEAN);
    }

    @Override
    public boolean markNoteAsInternal() {
        return cursor.requiredScalar("markNoteAsInternal", LeafType.BOOLEAN);
    }

    @Override
    public boolean readWikiPage() {
        return cursor.requiredScalar("readWikiPage", LeafType.BOOLEAN);
    }
}
