package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiXrayReportSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiXrayReportSelectorImpl implements GitLabAiXrayReportSelector {

    private final Cursor cursor;

    GitLabAiXrayReportSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String language() {
        return cursor.requiredScalar("language", LeafType.STRING);
    }
}
