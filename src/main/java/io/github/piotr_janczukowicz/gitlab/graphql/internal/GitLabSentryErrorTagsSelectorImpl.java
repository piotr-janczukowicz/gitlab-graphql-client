package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorTagsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabSentryErrorTagsSelectorImpl implements GitLabSentryErrorTagsSelector {

    private final Cursor cursor;

    GitLabSentryErrorTagsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String level() {
        return cursor.scalar("level", LeafType.STRING);
    }

    @Override
    public @Nullable String logger() {
        return cursor.scalar("logger", LeafType.STRING);
    }
}
