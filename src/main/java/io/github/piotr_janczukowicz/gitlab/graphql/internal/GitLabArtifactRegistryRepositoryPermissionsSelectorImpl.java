package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabArtifactRegistryRepositoryPermissionsSelectorImpl
        implements GitLabArtifactRegistryRepositoryPermissionsSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryRepositoryPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean createArtifact() {
        return cursor.requiredScalar("createArtifact", LeafType.BOOLEAN);
    }

    @Override
    public boolean createRepositoryUpstream() {
        return cursor.requiredScalar("createRepositoryUpstream", LeafType.BOOLEAN);
    }

    @Override
    public boolean createRoleAssignment() {
        return cursor.requiredScalar("createRoleAssignment", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteArtifact() {
        return cursor.requiredScalar("deleteArtifact", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteRepository() {
        return cursor.requiredScalar("deleteRepository", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteRepositoryUpstream() {
        return cursor.requiredScalar("deleteRepositoryUpstream", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteRoleAssignment() {
        return cursor.requiredScalar("deleteRoleAssignment", LeafType.BOOLEAN);
    }

    @Override
    public boolean readArtifact() {
        return cursor.requiredScalar("readArtifact", LeafType.BOOLEAN);
    }

    @Override
    public boolean readRepository() {
        return cursor.requiredScalar("readRepository", LeafType.BOOLEAN);
    }

    @Override
    public boolean readRoleAssignment() {
        return cursor.requiredScalar("readRoleAssignment", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateRepository() {
        return cursor.requiredScalar("updateRepository", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateRepositoryUpstream() {
        return cursor.requiredScalar("updateRepositoryUpstream", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateRoleAssignment() {
        return cursor.requiredScalar("updateRoleAssignment", LeafType.BOOLEAN);
    }
}
