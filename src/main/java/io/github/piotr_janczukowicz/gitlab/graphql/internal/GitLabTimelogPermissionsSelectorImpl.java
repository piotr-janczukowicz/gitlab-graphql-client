package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabTimelogPermissionsSelectorImpl implements GitLabTimelogPermissionsSelector {

    private final Cursor cursor;

    GitLabTimelogPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminTimelog() {
        return cursor.requiredScalar("adminTimelog", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteTimelog() {
        return cursor.requiredScalar("deleteTimelog", LeafType.BOOLEAN);
    }
}
