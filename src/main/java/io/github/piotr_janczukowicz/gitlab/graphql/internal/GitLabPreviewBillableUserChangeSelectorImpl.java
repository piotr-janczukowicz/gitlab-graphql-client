package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPreviewBillableUserChangeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabPreviewBillableUserChangeSelectorImpl implements GitLabPreviewBillableUserChangeSelector {

    private final Cursor cursor;

    GitLabPreviewBillableUserChangeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer newBillableUserCount() {
        return cursor.scalar("newBillableUserCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer seatsInSubscription() {
        return cursor.scalar("seatsInSubscription", LeafType.INT);
    }

    @Override
    public @Nullable Boolean willIncreaseOverage() {
        return cursor.scalar("willIncreaseOverage", LeafType.BOOLEAN);
    }
}
