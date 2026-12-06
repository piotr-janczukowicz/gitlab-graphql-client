package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigGroupV2Selector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStageV2Selector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiConfigStageV2SelectorImpl implements GitLabCiConfigStageV2Selector {

    private final Cursor cursor;

    GitLabCiConfigStageV2SelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> groups(final Function<GitLabCiConfigGroupV2Selector, R> selection) {
        return cursor.list("groups", child -> selection.apply(new GitLabCiConfigGroupV2SelectorImpl(child)));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }
}
