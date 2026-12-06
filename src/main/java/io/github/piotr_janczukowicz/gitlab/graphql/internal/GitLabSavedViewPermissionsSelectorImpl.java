package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSavedViewPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabSavedViewPermissionsSelectorImpl implements GitLabSavedViewPermissionsSelector {

    private final Cursor cursor;

    GitLabSavedViewPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean deleteSavedView() {
        return cursor.requiredScalar("deleteSavedView", LeafType.BOOLEAN);
    }

    @Override
    public boolean readSavedView() {
        return cursor.requiredScalar("readSavedView", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateSavedView() {
        return cursor.requiredScalar("updateSavedView", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateSavedViewVisibility() {
        return cursor.requiredScalar("updateSavedViewVisibility", LeafType.BOOLEAN);
    }
}
