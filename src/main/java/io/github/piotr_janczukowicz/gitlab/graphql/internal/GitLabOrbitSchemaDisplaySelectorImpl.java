package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaDisplaySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitSchemaDisplaySelectorImpl implements GitLabOrbitSchemaDisplaySelector {

    private final Cursor cursor;

    GitLabOrbitSchemaDisplaySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String color() {
        return cursor.scalar("color", LeafType.STRING);
    }

    @Override
    public @Nullable Integer size() {
        return cursor.scalar("size", LeafType.INT);
    }
}
