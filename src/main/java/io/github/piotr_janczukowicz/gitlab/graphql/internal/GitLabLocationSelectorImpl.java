package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAncestorTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLocationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabLocationSelectorImpl implements GitLabLocationSelector {

    private final Cursor cursor;

    GitLabLocationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> ancestors(final Function<GitLabAncestorTypeSelector, R> selection) {
        return cursor.list("ancestors", child -> selection.apply(new GitLabAncestorTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable String blobPath() {
        return cursor.scalar("blobPath", LeafType.STRING);
    }

    @Override
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean topLevel() {
        return cursor.scalar("topLevel", LeafType.BOOLEAN);
    }
}
