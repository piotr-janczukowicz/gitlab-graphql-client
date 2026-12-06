package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPathLockPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabPathLockPermissionsSelectorImpl implements GitLabPathLockPermissionsSelector {

    private final Cursor cursor;

    GitLabPathLockPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean deletePathLock() {
        return cursor.requiredScalar("deletePathLock", LeafType.BOOLEAN);
    }

    @Override
    public boolean destroyPathLock() {
        return cursor.requiredScalar("destroyPathLock", LeafType.BOOLEAN);
    }
}
