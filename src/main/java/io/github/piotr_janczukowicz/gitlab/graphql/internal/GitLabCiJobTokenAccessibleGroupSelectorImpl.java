package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAccessibleGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCiJobTokenAccessibleGroupSelectorImpl implements GitLabCiJobTokenAccessibleGroupSelector {

    private final Cursor cursor;

    GitLabCiJobTokenAccessibleGroupSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String avatarUrl() {
        return cursor.scalar("avatarUrl", LeafType.STRING);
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
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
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
