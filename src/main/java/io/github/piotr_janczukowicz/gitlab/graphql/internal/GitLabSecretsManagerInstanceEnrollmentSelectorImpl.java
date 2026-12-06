package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerInstanceEnrollmentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabSecretsManagerInstanceEnrollmentSelectorImpl
        implements GitLabSecretsManagerInstanceEnrollmentSelector {

    private final Cursor cursor;

    GitLabSecretsManagerInstanceEnrollmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean beta() {
        return cursor.requiredScalar("beta", LeafType.BOOLEAN);
    }

    @Override
    public boolean enrolled() {
        return cursor.requiredScalar("enrolled", LeafType.BOOLEAN);
    }
}
