package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryValidationMessageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDapFactoryValidationMessageSelectorImpl implements GitLabDapFactoryValidationMessageSelector {

    private final Cursor cursor;

    GitLabDapFactoryValidationMessageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String code() {
        return cursor.requiredScalar("code", LeafType.STRING);
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }
}
