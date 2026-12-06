package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceFeatureFlagSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabInstanceFeatureFlagSelectorImpl implements GitLabInstanceFeatureFlagSelector {

    private final Cursor cursor;

    GitLabInstanceFeatureFlagSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
