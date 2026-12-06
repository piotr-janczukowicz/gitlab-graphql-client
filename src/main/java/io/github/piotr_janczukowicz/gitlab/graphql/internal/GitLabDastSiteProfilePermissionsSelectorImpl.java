package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfilePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabDastSiteProfilePermissionsSelectorImpl implements GitLabDastSiteProfilePermissionsSelector {

    private final Cursor cursor;

    GitLabDastSiteProfilePermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean createOnDemandDastScan() {
        return cursor.requiredScalar("createOnDemandDastScan", LeafType.BOOLEAN);
    }
}
