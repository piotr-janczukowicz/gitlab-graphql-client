package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentVersionWarningSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAgentVersionWarningSelectorImpl implements GitLabAgentVersionWarningSelector {

    private final Cursor cursor;

    GitLabAgentVersionWarningSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public @Nullable String type() {
        return cursor.scalar("type", LeafType.STRING);
    }
}
