package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationStateCountsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabOrganizationStateCountsSelectorImpl implements GitLabOrganizationStateCountsSelector {

    private final Cursor cursor;

    GitLabOrganizationStateCountsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer active() {
        return cursor.scalar("active", LeafType.INT);
    }

    @Override
    public @Nullable Integer all() {
        return cursor.scalar("all", LeafType.INT);
    }

    @Override
    public @Nullable Integer inactive() {
        return cursor.scalar("inactive", LeafType.INT);
    }
}
