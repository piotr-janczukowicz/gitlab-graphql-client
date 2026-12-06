package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabDiscussionPermissionsSelectorImpl implements GitLabDiscussionPermissionsSelector {

    private final Cursor cursor;

    GitLabDiscussionPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean resolveNote() {
        return cursor.requiredScalar("resolveNote", LeafType.BOOLEAN);
    }
}
