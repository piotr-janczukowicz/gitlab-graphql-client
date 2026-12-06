package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMemberPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabGroupMemberPermissionsSelectorImpl implements GitLabGroupMemberPermissionsSelector {

    private final Cursor cursor;

    GitLabGroupMemberPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean createCustomEmoji() {
        return cursor.requiredScalar("createCustomEmoji", LeafType.BOOLEAN);
    }

    @Override
    public boolean createProjects() {
        return cursor.requiredScalar("createProjects", LeafType.BOOLEAN);
    }

    @Override
    public boolean readGroup() {
        return cursor.requiredScalar("readGroup", LeafType.BOOLEAN);
    }

    @Override
    public boolean removeGroup() {
        return cursor.requiredScalar("removeGroup", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewEditPage() {
        return cursor.requiredScalar("viewEditPage", LeafType.BOOLEAN);
    }
}
