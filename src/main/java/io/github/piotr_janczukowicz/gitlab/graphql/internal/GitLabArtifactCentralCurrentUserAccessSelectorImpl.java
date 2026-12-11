package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralCurrentUserAccessSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabArtifactCentralCurrentUserAccessSelectorImpl
        implements GitLabArtifactCentralCurrentUserAccessSelector {

    private final Cursor cursor;

    GitLabArtifactCentralCurrentUserAccessSelectorImpl(final Cursor cursor) {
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
