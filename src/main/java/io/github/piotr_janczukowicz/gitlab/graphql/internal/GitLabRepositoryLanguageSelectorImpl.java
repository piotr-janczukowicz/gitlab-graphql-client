package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryLanguageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabRepositoryLanguageSelectorImpl implements GitLabRepositoryLanguageSelector {

    private final Cursor cursor;

    GitLabRepositoryLanguageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String color() {
        return cursor.scalar("color", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Double share() {
        return cursor.scalar("share", LeafType.FLOAT);
    }
}
