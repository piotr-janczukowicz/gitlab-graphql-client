package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImagePullSecretsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabImagePullSecretsSelectorImpl implements GitLabImagePullSecretsSelector {

    private final Cursor cursor;

    GitLabImagePullSecretsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String namespace() {
        return cursor.requiredScalar("namespace", LeafType.STRING);
    }
}
