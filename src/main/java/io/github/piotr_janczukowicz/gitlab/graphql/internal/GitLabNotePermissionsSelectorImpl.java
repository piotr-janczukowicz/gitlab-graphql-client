package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabNotePermissionsSelectorImpl implements GitLabNotePermissionsSelector {

    private final Cursor cursor;

    GitLabNotePermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminNote() {
        return cursor.requiredScalar("adminNote", LeafType.BOOLEAN);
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
    public boolean readNote() {
        return cursor.requiredScalar("readNote", LeafType.BOOLEAN);
    }

    @Override
    public boolean repositionNote() {
        return cursor.requiredScalar("repositionNote", LeafType.BOOLEAN);
    }

    @Override
    public boolean resolveNote() {
        return cursor.requiredScalar("resolveNote", LeafType.BOOLEAN);
    }
}
