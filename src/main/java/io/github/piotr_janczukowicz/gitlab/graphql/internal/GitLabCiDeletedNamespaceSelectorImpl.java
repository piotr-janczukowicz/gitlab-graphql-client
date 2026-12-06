package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDeletedNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCiDeletedNamespaceSelectorImpl implements GitLabCiDeletedNamespaceSelector {

    private final Cursor cursor;

    GitLabCiDeletedNamespaceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }
}
