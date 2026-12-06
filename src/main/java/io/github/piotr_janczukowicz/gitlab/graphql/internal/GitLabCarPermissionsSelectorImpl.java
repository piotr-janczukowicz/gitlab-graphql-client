package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCarPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabCarPermissionsSelectorImpl implements GitLabCarPermissionsSelector {

    private final Cursor cursor;

    GitLabCarPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean deleteMergeTrainCar() {
        return cursor.requiredScalar("deleteMergeTrainCar", LeafType.BOOLEAN);
    }
}
