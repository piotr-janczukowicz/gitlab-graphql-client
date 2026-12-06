package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemLinkedResourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabWorkItemLinkedResourceSelectorImpl implements GitLabWorkItemLinkedResourceSelector {

    private final Cursor cursor;

    GitLabWorkItemLinkedResourceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
