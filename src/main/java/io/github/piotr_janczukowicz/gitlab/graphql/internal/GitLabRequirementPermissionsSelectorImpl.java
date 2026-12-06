package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabRequirementPermissionsSelectorImpl implements GitLabRequirementPermissionsSelector {

    private final Cursor cursor;

    GitLabRequirementPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminRequirement() {
        return cursor.requiredScalar("adminRequirement", LeafType.BOOLEAN);
    }

    @Override
    public boolean createRequirement() {
        return cursor.requiredScalar("createRequirement", LeafType.BOOLEAN);
    }

    @Override
    public boolean destroyRequirement() {
        return cursor.requiredScalar("destroyRequirement", LeafType.BOOLEAN);
    }

    @Override
    public boolean readRequirement() {
        return cursor.requiredScalar("readRequirement", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateRequirement() {
        return cursor.requiredScalar("updateRequirement", LeafType.BOOLEAN);
    }
}
