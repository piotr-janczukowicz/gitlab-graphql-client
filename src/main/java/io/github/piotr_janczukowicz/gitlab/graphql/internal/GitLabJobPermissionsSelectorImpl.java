package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabJobPermissionsSelectorImpl implements GitLabJobPermissionsSelector {

    private final Cursor cursor;

    GitLabJobPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean cancelBuild() {
        return cursor.requiredScalar("cancelBuild", LeafType.BOOLEAN);
    }

    @Override
    public boolean readBuild() {
        return cursor.requiredScalar("readBuild", LeafType.BOOLEAN);
    }

    @Override
    public boolean readJobArtifacts() {
        return cursor.requiredScalar("readJobArtifacts", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateBuild() {
        return cursor.requiredScalar("updateBuild", LeafType.BOOLEAN);
    }
}
