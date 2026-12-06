package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicDescendantCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabEpicDescendantCountSelectorImpl implements GitLabEpicDescendantCountSelector {

    private final Cursor cursor;

    GitLabEpicDescendantCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer closedEpics() {
        return cursor.scalar("closedEpics", LeafType.INT);
    }

    @Override
    public @Nullable Integer closedIssues() {
        return cursor.scalar("closedIssues", LeafType.INT);
    }

    @Override
    public @Nullable Integer openedEpics() {
        return cursor.scalar("openedEpics", LeafType.INT);
    }

    @Override
    public @Nullable Integer openedIssues() {
        return cursor.scalar("openedIssues", LeafType.INT);
    }
}
