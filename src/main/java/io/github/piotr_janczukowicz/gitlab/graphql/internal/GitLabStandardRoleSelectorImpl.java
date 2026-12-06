package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabStandardRoleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabStandardRoleSelectorImpl implements GitLabStandardRoleSelector {

    private final Cursor cursor;

    GitLabStandardRoleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int accessLevel() {
        return cursor.requiredScalar("accessLevel", LeafType.INT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String detailsPath() {
        return cursor.scalar("detailsPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }
}
