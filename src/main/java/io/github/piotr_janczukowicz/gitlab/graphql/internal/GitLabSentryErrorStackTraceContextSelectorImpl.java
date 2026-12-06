package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStackTraceContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabSentryErrorStackTraceContextSelectorImpl implements GitLabSentryErrorStackTraceContextSelector {

    private final Cursor cursor;

    GitLabSentryErrorStackTraceContextSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String code() {
        return cursor.requiredScalar("code", LeafType.STRING);
    }

    @Override
    public int line() {
        return cursor.requiredScalar("line", LeafType.INT);
    }
}
