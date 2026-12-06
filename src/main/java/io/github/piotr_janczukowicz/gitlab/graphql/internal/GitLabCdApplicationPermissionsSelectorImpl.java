package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabCdApplicationPermissionsSelectorImpl implements GitLabCdApplicationPermissionsSelector {

    private final Cursor cursor;

    GitLabCdApplicationPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean createCdApplicationFlowDefinition() {
        return cursor.requiredScalar("createCdApplicationFlowDefinition", LeafType.BOOLEAN);
    }

    @Override
    public boolean createCdApplicationLink() {
        return cursor.requiredScalar("createCdApplicationLink", LeafType.BOOLEAN);
    }

    @Override
    public boolean createCdRollout() {
        return cursor.requiredScalar("createCdRollout", LeafType.BOOLEAN);
    }

    @Override
    public boolean createCdService() {
        return cursor.requiredScalar("createCdService", LeafType.BOOLEAN);
    }

    @Override
    public boolean createCdVersionSet() {
        return cursor.requiredScalar("createCdVersionSet", LeafType.BOOLEAN);
    }

    @Override
    public boolean readCdApplication() {
        return cursor.requiredScalar("readCdApplication", LeafType.BOOLEAN);
    }

    @Override
    public boolean resolveCdRolloutGate() {
        return cursor.requiredScalar("resolveCdRolloutGate", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateCdApplication() {
        return cursor.requiredScalar("updateCdApplication", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateCdService() {
        return cursor.requiredScalar("updateCdService", LeafType.BOOLEAN);
    }
}
