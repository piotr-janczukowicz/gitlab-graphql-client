package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathEdgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyPathEdgeSelectorImpl implements GitLabDependencyPathEdgeSelector {

    private final Cursor cursor;

    GitLabDependencyPathEdgeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String cursor() {
        return cursor.requiredScalar("cursor", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R node(final Function<GitLabDependencyPathSelector, R> selection) {
        return cursor.object("node", child -> selection.apply(new GitLabDependencyPathSelectorImpl(child)));
    }
}
