package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertStatusCountsTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAlertManagementAlertStatusCountsTypeSelectorImpl
        implements GitLabAlertManagementAlertStatusCountsTypeSelector {

    private final Cursor cursor;

    GitLabAlertManagementAlertStatusCountsTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer acknowledged() {
        return cursor.scalar("acknowledged", LeafType.INT);
    }

    @Override
    public @Nullable Integer all() {
        return cursor.scalar("all", LeafType.INT);
    }

    @Override
    public @Nullable Integer ignored() {
        return cursor.scalar("ignored", LeafType.INT);
    }

    @Override
    public @Nullable Integer open() {
        return cursor.scalar("open", LeafType.INT);
    }

    @Override
    public @Nullable Integer resolved() {
        return cursor.scalar("resolved", LeafType.INT);
    }

    @Override
    public @Nullable Integer triggered() {
        return cursor.scalar("triggered", LeafType.INT);
    }
}
