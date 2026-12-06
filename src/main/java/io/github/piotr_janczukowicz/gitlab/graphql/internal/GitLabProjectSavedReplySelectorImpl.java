package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSavedReplySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabProjectSavedReplySelectorImpl implements GitLabProjectSavedReplySelector {

    private final Cursor cursor;

    GitLabProjectSavedReplySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String content() {
        return cursor.requiredScalar("content", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
