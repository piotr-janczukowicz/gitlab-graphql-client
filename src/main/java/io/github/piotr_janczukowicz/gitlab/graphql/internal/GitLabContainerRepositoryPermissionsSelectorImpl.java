package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabContainerRepositoryPermissionsSelectorImpl implements GitLabContainerRepositoryPermissionsSelector {

    private final Cursor cursor;

    GitLabContainerRepositoryPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean destroyContainerRepository() {
        return cursor.requiredScalar("destroyContainerRepository", LeafType.BOOLEAN);
    }
}
