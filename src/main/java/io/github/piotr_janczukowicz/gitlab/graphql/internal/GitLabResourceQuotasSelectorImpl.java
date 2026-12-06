package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceQuotasSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabResourceQuotasSelectorImpl implements GitLabResourceQuotasSelector {

    private final Cursor cursor;

    GitLabResourceQuotasSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String cpu() {
        return cursor.requiredScalar("cpu", LeafType.STRING);
    }

    @Override
    public String memory() {
        return cursor.requiredScalar("memory", LeafType.STRING);
    }
}
