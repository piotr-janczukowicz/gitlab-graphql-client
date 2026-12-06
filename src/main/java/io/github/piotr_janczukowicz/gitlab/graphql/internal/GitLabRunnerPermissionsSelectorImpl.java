package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabRunnerPermissionsSelectorImpl implements GitLabRunnerPermissionsSelector {

    private final Cursor cursor;

    GitLabRunnerPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean assignRunner() {
        return cursor.requiredScalar("assignRunner", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteRunner() {
        return cursor.requiredScalar("deleteRunner", LeafType.BOOLEAN);
    }

    @Override
    public boolean readRunner() {
        return cursor.requiredScalar("readRunner", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateRunner() {
        return cursor.requiredScalar("updateRunner", LeafType.BOOLEAN);
    }
}
