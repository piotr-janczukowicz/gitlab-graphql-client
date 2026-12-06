package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDescriptionTemplateSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemDescriptionTemplateSelectorImpl implements GitLabWorkItemDescriptionTemplateSelector {

    private final Cursor cursor;

    GitLabWorkItemDescriptionTemplateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String category() {
        return cursor.scalar("category", LeafType.STRING);
    }

    @Override
    public @Nullable String content() {
        return cursor.scalar("content", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable BigInteger projectId() {
        return cursor.scalar("projectId", LeafType.BIG_INTEGER);
    }
}
