package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFeatureFlagSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabFeatureFlagSelectorImpl implements GitLabFeatureFlagSelector {

    private final Cursor cursor;

    GitLabFeatureFlagSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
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
    public String reference() {
        return cursor.requiredScalar("reference", LeafType.STRING);
    }
}
