package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComponentVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabComponentVersionSelectorImpl implements GitLabComponentVersionSelector {

    private final Cursor cursor;

    GitLabComponentVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String version() {
        return cursor.requiredScalar("version", LeafType.STRING);
    }
}
