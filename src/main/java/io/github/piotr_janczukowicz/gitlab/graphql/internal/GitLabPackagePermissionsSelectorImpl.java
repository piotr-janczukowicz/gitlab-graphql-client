package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabPackagePermissionsSelectorImpl implements GitLabPackagePermissionsSelector {

    private final Cursor cursor;

    GitLabPackagePermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean destroyPackage() {
        return cursor.requiredScalar("destroyPackage", LeafType.BOOLEAN);
    }
}
