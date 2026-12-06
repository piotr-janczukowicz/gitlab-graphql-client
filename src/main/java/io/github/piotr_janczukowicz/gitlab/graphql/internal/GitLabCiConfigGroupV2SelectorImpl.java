package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigGroupV2Selector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigJobV2Selector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiConfigGroupV2SelectorImpl implements GitLabCiConfigGroupV2Selector {

    private final Cursor cursor;

    GitLabCiConfigGroupV2SelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> jobs(final Function<GitLabCiConfigJobV2Selector, R> selection) {
        return cursor.list("jobs", child -> selection.apply(new GitLabCiConfigJobV2SelectorImpl(child)));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Integer size() {
        return cursor.scalar("size", LeafType.INT);
    }
}
