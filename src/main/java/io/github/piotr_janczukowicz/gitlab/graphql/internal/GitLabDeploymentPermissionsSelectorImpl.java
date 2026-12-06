package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabDeploymentPermissionsSelectorImpl implements GitLabDeploymentPermissionsSelector {

    private final Cursor cursor;

    GitLabDeploymentPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean approveDeployment() {
        return cursor.requiredScalar("approveDeployment", LeafType.BOOLEAN);
    }

    @Override
    public boolean destroyDeployment() {
        return cursor.requiredScalar("destroyDeployment", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateDeployment() {
        return cursor.requiredScalar("updateDeployment", LeafType.BOOLEAN);
    }
}
