package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryAssignedRoleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabArtifactRegistryAssignedRoleSelectorImpl implements GitLabArtifactRegistryAssignedRoleSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryAssignedRoleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String key() {
        return cursor.requiredScalar("key", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
