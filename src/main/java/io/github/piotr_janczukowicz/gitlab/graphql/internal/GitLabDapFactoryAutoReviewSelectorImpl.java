package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryAutoReviewSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabDapFactoryAutoReviewSelectorImpl implements GitLabDapFactoryAutoReviewSelector {

    private final Cursor cursor;

    GitLabDapFactoryAutoReviewSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean available() {
        return cursor.requiredScalar("available", LeafType.BOOLEAN);
    }

    @Override
    public boolean decisionsAvailable() {
        return cursor.requiredScalar("decisionsAvailable", LeafType.BOOLEAN);
    }

    @Override
    public boolean decisionsEnabled() {
        return cursor.requiredScalar("decisionsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean decisionsLocked() {
        return cursor.requiredScalar("decisionsLocked", LeafType.BOOLEAN);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean locked() {
        return cursor.requiredScalar("locked", LeafType.BOOLEAN);
    }
}
