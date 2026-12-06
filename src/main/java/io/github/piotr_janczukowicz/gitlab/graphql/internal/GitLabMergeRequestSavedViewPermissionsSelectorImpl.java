package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSavedViewPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabMergeRequestSavedViewPermissionsSelectorImpl
        implements GitLabMergeRequestSavedViewPermissionsSelector {

    private final Cursor cursor;

    GitLabMergeRequestSavedViewPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean deleteSavedView() {
        return cursor.requiredScalar("deleteSavedView", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateSavedView() {
        return cursor.requiredScalar("updateSavedView", LeafType.BOOLEAN);
    }
}
