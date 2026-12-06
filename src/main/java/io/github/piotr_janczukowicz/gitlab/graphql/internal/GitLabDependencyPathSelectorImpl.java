package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathPartialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyPathSelectorImpl implements GitLabDependencyPathSelector {

    private final Cursor cursor;

    GitLabDependencyPathSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean isCyclic() {
        return cursor.requiredScalar("isCyclic", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> path(final Function<GitLabDependencyPathPartialSelector, R> selection) {
        return cursor.requiredList(
                "path", child -> selection.apply(new GitLabDependencyPathPartialSelectorImpl(child)));
    }
}
