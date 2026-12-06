package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDiffSelectorImpl implements GitLabDiffSelector {

    private final Cursor cursor;

    GitLabDiffSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String aMode() {
        return cursor.scalar("aMode", LeafType.STRING);
    }

    @Override
    public @Nullable String bMode() {
        return cursor.scalar("bMode", LeafType.STRING);
    }

    @Override
    public @Nullable String collapsed() {
        return cursor.scalar("collapsed", LeafType.STRING);
    }

    @Override
    public @Nullable String deletedFile() {
        return cursor.scalar("deletedFile", LeafType.STRING);
    }

    @Override
    public @Nullable String diff() {
        return cursor.scalar("diff", LeafType.STRING);
    }

    @Override
    public @Nullable String newFile() {
        return cursor.scalar("newFile", LeafType.STRING);
    }

    @Override
    public @Nullable String newPath() {
        return cursor.scalar("newPath", LeafType.STRING);
    }

    @Override
    public @Nullable String oldPath() {
        return cursor.scalar("oldPath", LeafType.STRING);
    }

    @Override
    public @Nullable String renamedFile() {
        return cursor.scalar("renamedFile", LeafType.STRING);
    }

    @Override
    public @Nullable String tooLarge() {
        return cursor.scalar("tooLarge", LeafType.STRING);
    }
}
