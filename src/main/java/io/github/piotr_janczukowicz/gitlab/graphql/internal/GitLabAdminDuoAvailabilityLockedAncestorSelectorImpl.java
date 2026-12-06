package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminDuoAvailabilityLockedAncestorSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAdminDuoAvailabilityLockedAncestorSelectorImpl
        implements GitLabAdminDuoAvailabilityLockedAncestorSelector {

    private final Cursor cursor;

    GitLabAdminDuoAvailabilityLockedAncestorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String fullPath() {
        return cursor.requiredScalar("fullPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }
}
