package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileAuthSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDastSiteProfileAuthSelectorImpl implements GitLabDastSiteProfileAuthSelector {

    private final Cursor cursor;

    GitLabDastSiteProfileAuthSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean enabled() {
        return cursor.scalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String password() {
        return cursor.scalar("password", LeafType.STRING);
    }

    @Override
    public @Nullable String passwordField() {
        return cursor.scalar("passwordField", LeafType.STRING);
    }

    @Override
    public @Nullable String submitField() {
        return cursor.scalar("submitField", LeafType.STRING);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }

    @Override
    public @Nullable String username() {
        return cursor.scalar("username", LeafType.STRING);
    }

    @Override
    public @Nullable String usernameField() {
        return cursor.scalar("usernameField", LeafType.STRING);
    }
}
