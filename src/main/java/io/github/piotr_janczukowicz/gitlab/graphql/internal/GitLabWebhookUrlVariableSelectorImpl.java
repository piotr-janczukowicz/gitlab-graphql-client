package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookUrlVariableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabWebhookUrlVariableSelectorImpl implements GitLabWebhookUrlVariableSelector {

    private final Cursor cursor;

    GitLabWebhookUrlVariableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String key() {
        return cursor.requiredScalar("key", LeafType.STRING);
    }
}
