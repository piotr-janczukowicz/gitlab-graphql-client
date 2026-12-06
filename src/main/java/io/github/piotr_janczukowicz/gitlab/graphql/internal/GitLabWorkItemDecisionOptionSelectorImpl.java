package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionOptionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemDecisionOptionSelectorImpl implements GitLabWorkItemDecisionOptionSelector {

    private final Cursor cursor;

    GitLabWorkItemDecisionOptionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String content() {
        return cursor.requiredScalar("content", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean recommended() {
        return cursor.requiredScalar("recommended", LeafType.BOOLEAN);
    }

    @Override
    public boolean selected() {
        return cursor.requiredScalar("selected", LeafType.BOOLEAN);
    }
}
