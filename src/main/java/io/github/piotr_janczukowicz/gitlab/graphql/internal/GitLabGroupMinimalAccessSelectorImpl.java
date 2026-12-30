package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMinimalAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupMinimalAccessSelectorImpl implements GitLabGroupMinimalAccessSelector {

    private final Cursor cursor;

    GitLabGroupMinimalAccessSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String avatarUrl() {
        return cursor.scalar("avatarUrl", LeafType.STRING);
    }

    @Override
    public String fullName() {
        return cursor.requiredScalar("fullName", LeafType.STRING);
    }

    @Override
    public String fullPath() {
        return cursor.requiredScalar("fullPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(final Function<GitLabGroupPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabGroupPermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }
}
