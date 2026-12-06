package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabUserPermissionsSelectorImpl implements GitLabUserPermissionsSelector {

    private final Cursor cursor;

    GitLabUserPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean createSnippet() {
        return cursor.requiredScalar("createSnippet", LeafType.BOOLEAN);
    }
}
