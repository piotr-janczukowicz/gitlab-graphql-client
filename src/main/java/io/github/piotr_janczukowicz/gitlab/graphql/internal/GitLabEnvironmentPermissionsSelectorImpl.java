package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabEnvironmentPermissionsSelectorImpl implements GitLabEnvironmentPermissionsSelector {

    private final Cursor cursor;

    GitLabEnvironmentPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean destroyEnvironment() {
        return cursor.requiredScalar("destroyEnvironment", LeafType.BOOLEAN);
    }

    @Override
    public boolean stopEnvironment() {
        return cursor.requiredScalar("stopEnvironment", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateEnvironment() {
        return cursor.requiredScalar("updateEnvironment", LeafType.BOOLEAN);
    }
}
