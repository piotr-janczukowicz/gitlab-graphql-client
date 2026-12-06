package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPrometheusAlertSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabPrometheusAlertSelectorImpl implements GitLabPrometheusAlertSelector {

    private final Cursor cursor;

    GitLabPrometheusAlertSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String humanizedText() {
        return cursor.requiredScalar("humanizedText", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }
}
