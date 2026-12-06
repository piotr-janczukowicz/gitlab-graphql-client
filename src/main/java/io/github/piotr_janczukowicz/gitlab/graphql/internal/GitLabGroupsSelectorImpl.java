package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitDataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupsSelectorImpl implements GitLabGroupsSelector {

    private final Cursor cursor;

    GitLabGroupsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R commit(final Function<GitLabCommitSelector, R> selection) {
        return cursor.requiredObject("commit", child -> selection.apply(new GitLabCommitSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commitData(final Function<GitLabCommitDataSelector, R> selection) {
        return cursor.object("commitData", child -> selection.apply(new GitLabCommitDataSelectorImpl(child)));
    }

    @Override
    public int lineno() {
        return cursor.requiredScalar("lineno", LeafType.INT);
    }

    @Override
    public List<String> lines() {
        return cursor.requiredScalarList("lines", LeafType.STRING);
    }

    @Override
    public @Nullable String previousPath() {
        return cursor.scalar("previousPath", LeafType.STRING);
    }

    @Override
    public int span() {
        return cursor.requiredScalar("span", LeafType.INT);
    }
}
