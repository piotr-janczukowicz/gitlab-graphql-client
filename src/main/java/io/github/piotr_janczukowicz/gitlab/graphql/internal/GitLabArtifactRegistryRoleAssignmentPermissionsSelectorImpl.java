package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRoleAssignmentPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabArtifactRegistryRoleAssignmentPermissionsSelectorImpl
        implements GitLabArtifactRegistryRoleAssignmentPermissionsSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryRoleAssignmentPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean leave() {
        return cursor.requiredScalar("leave", LeafType.BOOLEAN);
    }

    @Override
    public boolean removeMember() {
        return cursor.requiredScalar("removeMember", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateRole() {
        return cursor.requiredScalar("updateRole", LeafType.BOOLEAN);
    }
}
