package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemStatusCountSelectorImpl implements GitLabWorkItemStatusCountSelector {

    private final Cursor cursor;

    GitLabWorkItemStatusCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String count() {
        return cursor.scalar("count", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R status(final Function<GitLabWorkItemStatusSelector, R> selection) {
        return cursor.requiredObject("status", child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)));
    }
}
