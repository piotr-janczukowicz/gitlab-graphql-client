package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabStatusActionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabStatusActionSelectorImpl implements GitLabStatusActionSelector {

    private final Cursor cursor;

    GitLabStatusActionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String buttonTitle() {
        return cursor.scalar("buttonTitle", LeafType.STRING);
    }

    @Override
    public @Nullable String confirmationMessage() {
        return cursor.scalar("confirmationMessage", LeafType.STRING);
    }

    @Override
    public @Nullable String icon() {
        return cursor.scalar("icon", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String method() {
        return cursor.scalar("method", LeafType.STRING);
    }

    @Override
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }
}
