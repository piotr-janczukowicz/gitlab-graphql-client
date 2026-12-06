package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabContainerRepositoryTagPermissionsSelectorImpl
        implements GitLabContainerRepositoryTagPermissionsSelector {

    private final Cursor cursor;

    GitLabContainerRepositoryTagPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean destroyContainerRepositoryTag() {
        return cursor.requiredScalar("destroyContainerRepositoryTag", LeafType.BOOLEAN);
    }
}
