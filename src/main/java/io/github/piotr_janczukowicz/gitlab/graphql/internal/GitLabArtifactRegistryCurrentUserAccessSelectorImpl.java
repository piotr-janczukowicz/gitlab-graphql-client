package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryCurrentUserAccessSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabArtifactRegistryCurrentUserAccessSelectorImpl
        implements GitLabArtifactRegistryCurrentUserAccessSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryCurrentUserAccessSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean canReadInheritedRoles() {
        return cursor.requiredScalar("canReadInheritedRoles", LeafType.BOOLEAN);
    }

    @Override
    public boolean remainsAdmin() {
        return cursor.requiredScalar("remainsAdmin", LeafType.BOOLEAN);
    }

    @Override
    public boolean retainsAccess() {
        return cursor.requiredScalar("retainsAccess", LeafType.BOOLEAN);
    }
}
