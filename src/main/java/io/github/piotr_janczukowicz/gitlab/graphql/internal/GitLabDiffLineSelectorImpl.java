package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffLineSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDiffLineSelectorImpl implements GitLabDiffLineSelector {

    private final Cursor cursor;

    GitLabDiffLineSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean canReceiveSuggestion() {
        return cursor.requiredScalar("canReceiveSuggestion", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String lineCode() {
        return cursor.scalar("lineCode", LeafType.STRING);
    }

    @Override
    public @Nullable Integer newLine() {
        return cursor.scalar("newLine", LeafType.INT);
    }

    @Override
    public @Nullable Integer oldLine() {
        return cursor.scalar("oldLine", LeafType.INT);
    }

    @Override
    public @Nullable String richText() {
        return cursor.scalar("richText", LeafType.STRING);
    }

    @Override
    public @Nullable String text() {
        return cursor.scalar("text", LeafType.STRING);
    }

    @Override
    public @Nullable String type() {
        return cursor.scalar("type", LeafType.STRING);
    }
}
