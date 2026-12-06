package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExternalStatusCheckSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabExternalStatusCheckSelectorImpl implements GitLabExternalStatusCheckSelector {

    private final Cursor cursor;

    GitLabExternalStatusCheckSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String externalUrl() {
        return cursor.requiredScalar("externalUrl", LeafType.STRING);
    }

    @Override
    public boolean hmac() {
        return cursor.requiredScalar("hmac", LeafType.BOOLEAN);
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
