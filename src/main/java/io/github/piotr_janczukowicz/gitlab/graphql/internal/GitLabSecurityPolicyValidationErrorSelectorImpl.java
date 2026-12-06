package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyValidationErrorSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityPolicyValidationErrorSelectorImpl implements GitLabSecurityPolicyValidationErrorSelector {

    private final Cursor cursor;

    GitLabSecurityPolicyValidationErrorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String field() {
        return cursor.requiredScalar("field", LeafType.STRING);
    }

    @Override
    public @Nullable Integer index() {
        return cursor.scalar("index", LeafType.INT);
    }

    @Override
    public String level() {
        return cursor.requiredScalar("level", LeafType.STRING);
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }
}
