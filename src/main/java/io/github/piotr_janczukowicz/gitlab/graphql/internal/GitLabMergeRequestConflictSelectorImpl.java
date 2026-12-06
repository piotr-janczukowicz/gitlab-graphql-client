package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestConflictSectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestConflictSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestConflictSelectorImpl implements GitLabMergeRequestConflictSelector {

    private final Cursor cursor;

    GitLabMergeRequestConflictSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String content() {
        return cursor.scalar("content", LeafType.STRING);
    }

    @Override
    public @Nullable String ourPath() {
        return cursor.scalar("ourPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> sections(
            final Function<GitLabMergeRequestConflictSectionSelector, R> selection) {
        return cursor.list(
                "sections", child -> selection.apply(new GitLabMergeRequestConflictSectionSelectorImpl(child)));
    }

    @Override
    public @Nullable String theirPath() {
        return cursor.scalar("theirPath", LeafType.STRING);
    }
}
