package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlameSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBlameSelectorImpl implements GitLabBlameSelector {

    private final Cursor cursor;

    GitLabBlameSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String firstLine() {
        return cursor.scalar("firstLine", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> groups(final Function<GitLabGroupsSelector, R> selection) {
        return cursor.list("groups", child -> selection.apply(new GitLabGroupsSelectorImpl(child)));
    }
}
