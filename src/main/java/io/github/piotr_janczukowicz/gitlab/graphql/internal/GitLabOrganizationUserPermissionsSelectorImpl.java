package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabOrganizationUserPermissionsSelectorImpl implements GitLabOrganizationUserPermissionsSelector {

    private final Cursor cursor;

    GitLabOrganizationUserPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminOrganization() {
        return cursor.requiredScalar("adminOrganization", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteOrganizationUser() {
        return cursor.requiredScalar("deleteOrganizationUser", LeafType.BOOLEAN);
    }
}
